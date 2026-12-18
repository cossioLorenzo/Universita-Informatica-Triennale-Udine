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
#include <sys/msg.h>
typedef struct{
    long mytype;
    char mchar[101];
}messaggio_t;

int main(int argc, char* argv[]){
    if(argc < 7){
        printf("errore\n");
        exit(1);
    }
    int msgqid = msgget(IPC_PRIVATE, 0666);
    if(msgqid < 0){
        perror("Errore");
        exit(EXIT_FAILURE);
    }
    pid_t proc;
    for(int i=1; i<=2; i++){
        proc = fork();
        if(proc < 0){
            perror("fork");
            exit(1);
        }
        if(proc==0){
            messaggio_t msg;
            msg.mytype = i;
            for(int j=0; j<3; j++){
                strcpy(msg.mchar, argv[((i - 1) * 3) + 1 + j]);
                if (msgsnd(msgqid, &msg, sizeof(messaggio_t) - sizeof(long), 0) < 0){
                    perror("errore send");
                    exit(1);
                }
            }
            exit(0);
        }
    }    
    printf("\n coda creata\n");
    messaggio_t msg;
    int val;
    for(int i=0; i<6; i++){
        val = msgrcv(msgqid, &msg, 100, -2, MSG_NOERROR);
        if(val < 0){
            perror("errorre");
            exit(1);
        }
        msg.mchar[val] = '\0';
        printf("Sono il padre e ho ricevuto il msg: %s di tipo %lu \n", msg.mchar, msg.mytype);
    }
    wait(NULL);
    wait(NULL);
    msgctl(msgqid, IPC_RMID, NULL);
    return 0;
}