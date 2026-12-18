#include <stdio.h>
#include <stdlib.h>
#include <unistd.h>
#include <sys/wait.h>
#include <sys/ipc.h>
#include <sys/types.h>
#include <sys/sem.h>
#include <time.h>
#include <sys/shm.h>
#include <errno.h>
#define SEMPERM 0600
typedef union _semun {
    int val;
    struct semid_ds *buf;
    unsigned short *array;
}semun;

int initSem(key_t key, int valoreIniziale){
    int status=0, semid;
    semid = semget(key, 1,  SEMPERM | IPC_CREAT | IPC_EXCL);
    if(semid == -1){
        if(errno == EEXIST){semid = semget(key,1,0);}
    }else{
        semun arg;
        arg.val = valoreIniziale;
        status = semctl(semid, 0, SETVAL, arg);
    }
    if(semid==-1 || status == -1){
        perror("initSem fallita");
    }
    return semid;
}

int waitSem(int semid) {
    struct sembuf wait_buf;

    wait_buf.sem_num = 0;
    wait_buf.sem_op = -1;
    if(semop(semid, &wait_buf, 1) == -1) {
        perror("waitSem fallita");
        exit(1);
    }
    return(0);
}

int signalSem(int semid) {
    struct sembuf signal_buf;

    signal_buf.sem_num = 0;
    signal_buf.sem_op = 1;
    if(semop(semid, &signal_buf, 1) == -1) {
        perror("signalSem fallita");
        exit(1);
    }
    return(0);
}

int main(){
    key_t key = 0x1234, key2 = 0x1235;
    int semid = initSem(key, 0); //semaforo inizialmente posto al valore 0. 
    //semid = semget(key, 1, IPC_CREAT|IPC_EXCL|0666)
    //semctl(semid, 0, SETVAL, 0);
    //int semid2 = semget(key2, 1, IPC_CREAT | IPC_EXCL | 0666);
    //semctl(semid2, 0, SETVAL, 1);
    int semid2 = initSem(key2,1);
    int shmid = shmget(IPC_PRIVATE, sizeof(int), 0666);
    if(shmid == -1){
        perror("Errore nel shmid");
        exit(1);
    }
    int* x;
    x = (int*) shmat(shmid, NULL, 0);
    pid_t proc = fork();
    if(proc == -1){
        perror("errore nella fork");
        exit(EXIT_FAILURE);
    }
    srand(time(NULL) ^ getpid());
    for(int i=0; i < 3; i++){
        if(proc == 0){
            waitSem(semid2);
            *x = (rand() % 13) + 1;
            signalSem(semid);
        }else{
            waitSem(semid);
            int y = (rand() % 13) + 1;
            if(y > *x){
                printf("Ha vinto processo padre: %d > %d\n", y, *x);
            }else if(*x > y){
                printf("Ha vinto processo figlio: %d > %d\n", *x, y);
            }else{
                printf("Pareggio: %d == %d\n", *x, y);
            }
            signalSem(semid2);
        }
    }
    shmdt(x);
    if(proc==0){
        exit(0);
    }else{
        wait(NULL);
        shmctl(shmid, IPC_RMID, NULL);
        semctl(semid, 0, IPC_RMID);
        semctl(semid2, 0, IPC_RMID);
        exit(0);
    }
}