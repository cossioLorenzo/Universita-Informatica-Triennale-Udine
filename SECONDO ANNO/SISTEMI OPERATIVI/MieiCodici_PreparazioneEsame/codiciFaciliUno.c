#include <stdio.h>
#include <errno.h>
#include <sys/msg.h>
#include <sys/wait.h>
#include <string.h>
#include <sys/ipc.h>
#include <stdlib.h>
#include <unistd.h>
#include <sys/stat.h>
#define SIZE 100
#define FLAGS 0666
//Figlio manda al padre una stringa
/*typedef struct{
    long mtype;
    char mstring[SIZE+1];
}messagge_t;*/
/* 
int main(int argc, char* argv[]){
    if(argc < 2){
        exit(1);
    }
    int msgqid = msgget(IPC_PRIVATE, IPC_CREAT | FLAGS);
    messagge_t msg;
    pid_t proc;
    proc = fork();
    if(proc < 0){
        perror("errore fork");
        exit(1);
    }else if(proc == 0){
        strcpy(msg.mstring, argv[1]);
        msg.mtype = 1;
        if(msgsnd(msgqid, &msg, sizeof(msg)-sizeof(long), 0) < 0){
            perror("errore send");
            exit(1);
        }
        exit(0);
    }else{
        if(msgrcv(msgqid, &msg, sizeof(msg)-sizeof(long), 1, 0) < 0){
            perror("errore rcv");
            exit(1);
        }
        printf("%s di tipo %lu",msg.mstring, msg.mtype);
        wait(NULL);
        msgctl(msgqid, IPC_RMID, NULL);
        exit(0);
    }
}

typedef struct{
    long mtype;
    unsigned long mvalue;
}messagge_t;
int main(int argc, char* argv[]){
    int msgqid = msgget(IPC_PRIVATE, IPC_CREAT | IPC_EXCL | FLAGS);
    pid_t proc;
    messagge_t msg;
    proc = fork();
    if(proc < 0){
        perror("...");
        exit(1);
    }else if(proc == 0){
        msg.mvalue = (unsigned long) getpid();
        msg.mtype = 1;
        if(msgsnd(msgqid, &msg, sizeof(msg)-sizeof(long), 0) < 0){
            perror("errore send");
            exit(1);
        }
        exit(EXIT_SUCCESS);
    }else{
        int val = msgrcv(msgqid, &msg, sizeof(msg)-sizeof(long), 1, 0) 
        if(val < 0){
            perror("errore rcv");
            exit(1);
        }
        printf("Ho ricevuto il valore %lu che è  di tipo: %ld\n", msg.mvalue, msg.mtype);
        wait(NULL);
        msgctl(msgqid, IPC_RMID, NULL);
        exit(0);
    }
}*/
//named pipe
/*
int main(){
    if(mkfifo("namepipe", 0644) < 0){
        perror("errore pipe");
        exit(1);
    }
    pid_t proc;
    int val;
    proc=fork();
    if(proc < 0){
        //classica gestione
    }else if(proc ==  0){
        unsigned long x;
        int fd = open("namedpipe", O_WRONLY);
        x = (unsigned long) getpid();
        val = write(fd, &x, sizeof(unsigned long));
        if(val < 0){
            perror("errore");
            close(fd);
            exit(1);
        }
        close(fd);
        exit(EXIT_SUCCESS);
    }else{
        int fd = open("namedpipe", O_RDONLY);
        unsigned long x;
        val = read(fd, &x, sizeof(x));
        if (val < 0){
            //...
        }
        printf("Ho letto %lu", x);
        close(fd);
        wait(NULL);
        exit(0);
    }
}

*/

//unnamed pipe
int main(){
    int pipefd[2], x;
    pid_t proc;
    if(pipe(pipefd) < 0){
        perror("pipe"); exit(1);
    }
    proc = fork();
    if(proc < 0){
        perror("errore");exit(1);
    }else if(proc == 0){
        close(pipefd[0]);
        x = (int) getpid();
        if(write(pipefd[1], &x, sizeof(int)) < 0){
            perror("write");
            close(pipefd[1]);
            exit(1);
        }
        close(pipefd[1]);
        exit(0);
    }else{
        close(pipefd[1]);
        if(read(pipefd[0], &x, sizeof(int)) < 0){
            perror("read");
            wait(NULL);
            close(pipefd[0]);
            exit(1);
        }
        printf("ho ricevuto %d\n", x);
        close(pipefd[0]);
        wait(NULL);
        exit(0);
    }
}