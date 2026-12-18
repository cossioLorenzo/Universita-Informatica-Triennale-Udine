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

int main(int argc, char* argv[]){
    key_t key = 0x1234;
    int shmid = shmget(key, 4*sizeof(char),IPC_CREAT | 0600);
    if(shmid ==-1){
        perror("Cè errore nel shmget");
        exit(-1);
    }
    pid_t proc = fork();
    if(proc == 0){
        char *stringa1;
        stringa1 = (char*) shmat(shmid, NULL, 0);
        strcpy(stringa1, "ehihj");
        shmdt(stringa1);
        exit(1);
    }else{
        wait(NULL);
        char* stringa2;
        stringa2 = (char*)shmat(shmid, NULL, SHM_RDONLY);
        printf("Ciao sono il padre con pid:%d, ho ricevuto dal figlio il valore: %s\n",getpid(),stringa2);
        shmdt(stringa2);
        shmctl(shmid, IPC_RMID, 0);
        exit(3);
    }
    return 0;
}
/**
 * int shmid;
    key_t key = 0x123;
    shmid = shmget(key, sizeof(int), SEMPERM | IPC_CREAT); //crea segmento di memoria condivisa, ritorna un id
    if(shmid==-1){
        perror("shmget fallita");
        exit(-1);
    }
    int* x = shmat(shmid,NULL,SHM_RDONLY); //salva su variabile locale il valore condiviso
    shmdt(&x); //dissocia la variabile locale dal segmento di memoria condivisa
    shmctl(shmid, IPC_RMID, NULL); //rimuove il segmento di memoria condivisa
 */