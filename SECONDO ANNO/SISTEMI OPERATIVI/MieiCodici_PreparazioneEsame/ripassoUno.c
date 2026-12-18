#include <stdio.h>
#include <stdlib.h>
#include <unistd.h>
#include <errno.h>
#include <sys/wait.h>
#include <sys/sem.h>
#include <sys/shm.h>
#include <sys/types.h>
#include <string.h>
#include <sys/msg.h>
#include <time.h>
#include <sys/stat.h>

int main(){
    //semget(IPC_PRIVATE, 1, IPC_CREAT | 0666);
    //semctl(semid, 0, SETVAL, 0);
    int pescatoUno = initSem(IPC_PRIVATE, 0);
    int pescatoDue = initSem(IPC_PRIVATE, 1);
    int valutato = initSem(IPC_PRIVATE, 1);
    pid_t proc;
    proc = fork();
    if (proc < 0){
        perror("chiudi");
        exit(1);
    }
    while(true){
        if(proc == 0){
            waitSem(pescatoDue);       //si aspetta che il secondo player abbia finito turno precedente
            pescaCarta();           //pesco (primo player pesca x primo)
            signalSem(pescatoUno);  //avviso il secondo player che ho pescato 
            waitSem(pescatoDue);    //aspetto finche secondo player non pesca
            waitSem(valutato);      //valuto (mutex con secondo player)
            valutaCarte();       
            signalSem(valutato);    //ho finito valutazione, avviso
            signalSem(pescatoUno)
        }else{                   
            waitSem(pescatoUno);    //aspetto che il primo player peschi
            pescaCarta();           //pesco
            signalSem(pescatoDue);  //ho finito di pescare, avviso il primo player. Si puo valutare
            waitSem(pescatoUno);
            waitSem(valutato);      //valuto (mutex con primo player)
            valutaCarte();          //
            signalSem(valutato);    //ho finito valutazione, avviso
            signalSem(pescatoDue)   //ho finito il turno
        }
    }
}

int main(){
    int shmid = shmget(IPC_PRIVATE, sizeof(int), 0666);
    int *x;
    x = shmat(shmid, NULL, 0);
    pid_t proc;
    if((proc = fork()) < 0){
        perror("stacca stacca");
        exit(EXIT_FAILURE);
    }else if(proc == 0){
        *x = (int) getpid();
        shmdt(x);
        exit(EXIT_SUCCESS);
    }else{
        wait(NULL);
        printf("%d",*x);
        shmdt(x);
        shmctl(shmid, IPC_RMID, 0);
        exit(0);
    }
}

void* funzione(void* arg){
    printf("%lu",pthread_self());
    pthread_exit(NULL);
}
int main(){
    pthread_t tid;
    if(pthread_create(&tid, NULL, funzione, NULL)!= 0){
        exit(1);
    }
    pthread_join(tid, NULL);
    exit(0);
}

int main(){
    if(mkfifo("fifo",0644) < 0){
        perror("error");
        exit(1);
    }
    pid_t proc = fork();
    if(proc < 0){
        perror("...");
        exit(1);
    }else if(proc == 0){
        int fd = open("fifo", O_WRONLY);
        int pid = (int) getpid();
        write(fd, &pid, sizeof(int));
        close(fd);
        exit(0);
    }else{
        int fd = open("fifo", O_RDONLY);
        int pid;
        if(read(fd,&pid, sizeof(int)) < 0){
            perror("errore");
            wait(NULL);
            close(fd);
            exit(0);
        }
        printf("%d", pid);
        close(fd);
        wait(NULL);
        exit(0);
    }
}

typedef struct{
    long mtype;
    int mvalue;
}messagge_t;
int main(){
    int msgqid = msgget(IPC_PRIVATE, IPC_CREAT|0644);
    messagge_t msg;
    pid_t proc;
    proc = fork();
    if(proc < 0){
        perror("errore");
        exit(1);
    }else if(proc == 0){
        msg.mtype = 1;
        msg.mvalue = (int) getpid();
        if(msgsnd(msgqid, &msg, sizeof(msg) - sizeof(long), 0)<0){
            perror("err");
            exit(1);
        }
        exit(0);
    }else{
        if(msgrcv(msgqid, &msg, sizeof(msg)-sizeof(long), 1, 0)<0){
            perror("...");
            wait(NULL);
            msgctl(msgqid, IPC_RMID, NULL);
            exit(1);
        };
        printf("%d di tipo %ld\n",msg.mvalue,msg.mtype);
        msgctl(msgqid, IPC_RMID, NULL);
        wait(NULL);
        exit(0);
    }
}