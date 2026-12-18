#include <stdio.h>
#include <stdlib.h>
#include <unistd.h>
#include <errno.h>
#include <pthread.h>
#include <string.h>
#include <sys/wait.h>
#include <sys/ipc.h>
#include <sys/sem.h>
#include <sys/shm.h>
#include <sys/msg.h>
#include <sys/stat.h>
#include <sys/select.h>
#include <fcntl.h>
/*
void* stampaTid(void* arg){
    pthread_t tid = pthread_self();
    printf("Ho come tid: %lu\n", (unsigned long) tid);
    pthread_exit(NULL);
}
int main(){
    pthread_t tid1;
    if(pthread_create(&tid1, NULL, stampaTid, NULL) != 0){
        exit(1);
    }
    pthread_join(tid1, NULL);
    printf("Sono l'ultimo thread e ho tid: %lu\n", (unsigned long) pthread_self());
    exit(0);
}*/
/*
//SELECT
int main(){
    fd_set set;
    FD_ZERO(&set);
    mkfifo("fifo", 0666);
    char buf[100];
    pid_t proc = fork();
    if(proc == 0){
        for(int i=1; i<= 3; i++){
            printf("Hai %d secondi prima di premere qualcosa\n", i);
            sleep(1);
        }
        int fd = open("fifo", O_WRONLY);
        write(fd, "ciao", 5);
        close(fd);
        exit(0);
    }
    int fd = open("fifo", O_RDONLY|O_NONBLOCK);
    FD_SET(0,&set);
    FD_SET(fd, &set);
    if(select(fd+1,&set, NULL,NULL,NULL) < 0){
        perror("errore");
        exit(1);
    }
    if(FD_ISSET(0,&set)){
        int byte = read(0,buf,sizeof(buf)-1);
        buf[byte] = '\0';
        write(1,buf,byte);
    }
    if(FD_ISSET(fd, &set)){
        int byte = read(fd,buf,sizeof(buf)-1);
        buf[byte] = '\0';
        printf("%s\n",buf);
    }
    wait(NULL);
    close(fd);
    exit(0);
}*/
//select facile
int main(){
    char buf[100];
    fd_set set;
    FD_ZERO(&set);
    FD_SET(0,&set);
    if(select(1,&set,NULL,NULL,NULL) < 0){
        perror("errore");
        exit(1);
    }
    if(FD_ISSET(0,&set)){
        int byte = (int) read(0,&buf,sizeof(buf)-1);
        buf[byte] = '\0';
        printf("Ho letto il val: %s\n",buf);
        exit(0);
    }
}