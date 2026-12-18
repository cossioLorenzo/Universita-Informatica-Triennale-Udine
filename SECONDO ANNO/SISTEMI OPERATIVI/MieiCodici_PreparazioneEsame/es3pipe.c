#include <stdio.h>
#include <sys/wait.h>
#include <stdlib.h>
#include <unistd.h>
#include <errno.h>
#include <string.h>

int main(int argc, char* argv[]){
    if(argc < 2){ 
        printf("error\n");
        exit(EXIT_FAILURE);
    }
    int fd1[2], fd2[2];
    if(pipe(fd1) < 0){
        perror("pipe errore");
        exit(EXIT_FAILURE);
    }
    if(pipe(fd2) < 0){
        perror("pipe2 errore");
        exit(EXIT_FAILURE);
    }
    char x[11], y[11];
    pid_t proc = fork();
    if(proc == 0){
        close(fd1[1]);
        close(fd2[0]);
        read(fd1[0], &x, 10*sizeof(char));
        int lun = strlen(x);
        int j=0;
        for(int i=lun-1; i>=0; i--){
            y[j] = x[i];
            j++;
        }
        y[lun] = '\0';
        close(fd1[0]);
        write(fd2[1], &y, 10*sizeof(char));
        close(fd2[1]);
        exit(EXIT_SUCCESS);
    }else{
        close(fd1[0]);
        close(fd2[1]);
        strcpy(x,argv[1]);
        write(fd1[1], &x, 10*sizeof(char));
        close(fd1[1]);
        read(fd2[0], &y, 10*sizeof(char));
        printf("%s\n",y);
        close(fd2[0]);
        wait(NULL);
        exit(EXIT_SUCCESS);
    }

}