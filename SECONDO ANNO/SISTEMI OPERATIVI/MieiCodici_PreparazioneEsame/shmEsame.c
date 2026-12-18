#include <stdio.h>
#include <stdlib.h>
#include <unistd.h>
#include <string.h>
#include <sys/types.h>
#include <sys/wait.h>
#include <sys/sem.h>
#include <sys/shm.h>
#include <sys/ipc.h>
#include <errno.h>

int main(){
    int shmid = shmget(IPC_PRIVATE, sizeof(int), 0666);
    if(shmid == -1){
        perror("id errato");
        exit(1);
    }
    int* x;
    x = (int*) shmat(shmid, NULL, 0);
    *x = (int) (getpid());
    pid_t proc = fork();
    if(proc == -1){
        perror("fork");
        exit(1);
    }
    if(proc==0){
        printf("%d\n",*x);
        shmdt(x);
        exit(0);
    }else{
        shmdt(x);
        wait(NULL);
        shmctl(shmid, IPC_RMID, 0);
        exit(0);
    }
}