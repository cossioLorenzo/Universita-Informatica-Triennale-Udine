#include <stdio.h>
#include <stdlib.h>
#include <unistd.h>
#include <errno.h>
#include <sys/wait.h>
#include <sys/types.h>
#include <sys/shm.h>
#include <sys/sem.h>
#include <sys/ipc.h>
#include <string.h>
#define SEMPERM 0600

typedef union _semun {
    int val;
    struct semid_ds *buf;
    unsigned short *array;
}semun;
int initSem(key_t key){
    int status=0, semid;
    semid = semget(key, 1,  SEMPERM | IPC_CREAT | IPC_EXCL);
    if(semid == -1){
        if(errno == EEXIST){semid = semget(key,1,0);}
    }else{
        semun arg;
        arg.val = 0;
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
/*
int main(int argc, char* argv[]){
    key_t key = 0x1234;
    int semid = initSem(key);
    //waitSem(semid) signalSem(semid)
    int shmid = shmget(IPC_PRIVATE, sizeof(int), 0600); //IPC_CREAT IPC_EXCL
    int* x;
    x = (int*) shmat(shmid, NULL, 0);
    pid_t proc;
    proc = fork();
    if(proc == 0){
        waitSem(semid);
        *x = 7;
        printf("Il mio pid è %d e quello di mio padre è: %d\nIl valore di x è: %d\n", getpid(), getppid(), *x);
        shmdt(x);
        exit(EXIT_SUCCESS);
    }else{
        *x = 1;
        printf("x vale: %d \n", *x);
        shmdt(x);
        sleep(2);
        signalSem(semid);
        printf("Il mio pid è: %d e quello di mio figlio è: %d\n",getpid(), proc);
        wait(NULL);
        shmctl(shmid, IPC_RMID, 0);
        exit(0);
    }
}
//int semid = semget(IPC_PRIVATE,1,IPC_CREAT|IPC_EXCL|0666)
// semctl(semid, 0, IPC_RMID)
// semctl(semid, 0, SETVAL, 0)
*/
int main(int argc, char* argv[]){
    key_t key1 = 0x1234, key2 = 0x1235;
    //int semid = semget(key1, 1, IPC_CREAT|IPC_EXCL|0600);
    int semid = initSem(key1);
    int shmid = shmget(key2, 10*sizeof(char), IPC_CREAT|IPC_EXCL|0666);
    if(errno == EEXIST){
        perror("Già esistente");
    }
    char* x;
    x = (char *) shmat(shmid, NULL, 0);
    pid_t proc = fork();
    if(proc == 0){
        strcpy(x,"ciao");
        signalSem(semid);
        shmdt(x);
        exit(EXIT_SUCCESS);
    }else{
        waitSem(semid);
        printf("Ho ricevuto dalla shared memory il valore di: %s\n", x);
        shmdt(x);
        shmctl(shmid, IPC_RMID, 0);
        wait(NULL);
        semctl(semid, 0, IPC_RMID);
        exit(0);
    }
}
