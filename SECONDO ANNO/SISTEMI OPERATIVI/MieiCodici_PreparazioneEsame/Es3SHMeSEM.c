#include <sys/types.h>
#include <sys/ipc.h>
#include <sys/sem.h>
#include <errno.h>
#include <stdlib.h>
#include <stdio.h>
#include <unistd.h>
#include <sys/wait.h>
#include <sys/shm.h>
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
        arg.val = 1;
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
int main(int argc, char* args[]){
    key_t key1 = 0x1234, key2=0x1357;
    int semid = initSem(key1);
    int shmid = shmget(key2, sizeof(int), 0600|IPC_CREAT);
    int* x;
    x = (int*) shmat(shmid, NULL,0);
    *x = 10;
    pid_t proc;
    proc = fork();
    if(proc==-1){
        perror("Big mistake nella fork");
        exit(-1);
    }
    if(proc==0){
        waitSem(semid);
        int *xA;
        xA = (int*) shmat(shmid, NULL, 0);
        *xA = (*xA) * 2;
        shmdt(xA);
        signalSem(semid);
        exit(2);
    }
    proc = fork();
    if(proc==0){
        waitSem(semid);
        int *xB;
        xB = (int*)shmat(shmid, NULL,0);
        *xB = (*xB) + 100;
        shmdt(xB);
        signalSem(semid);
        exit(3);
    }else{
        wait(NULL);
        wait(NULL);
        waitSem(semid);
        printf("Ciao sono il padre e ora leggo cosa cè scritto nella memoria condivisa\nC'è scritto: %d\n",*x);
        signalSem(semid);
        shmdt(x);
        shmctl(shmid, IPC_RMID, 0);
    }
    return 0;
}