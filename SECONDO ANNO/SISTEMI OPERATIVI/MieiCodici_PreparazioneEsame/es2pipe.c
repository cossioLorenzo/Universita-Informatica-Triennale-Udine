#include <stdio.h>
#include <stdlib.h>
#include <unistd.h>
#include <sys/wait.h>
#include <errno.h>
#include <string.h>

int main(int argc, char* argv[]){
    if(argc < 7){
        exit(EXIT_FAILURE);
    }
    int pipefd1[2];
    int pipefd2[2];
    pid_t proc;
    if(pipe(pipefd1) < 0){
        perror("pipe");
        exit(EXIT_FAILURE);
    }
    if( (proc = fork()) == 0){
        close(pipefd1[0]);
        for(int i=1; i<=3; i++){
            char x[11];
            strcpy(x,argv[i]);
            write(pipefd1[1], &x, 10*sizeof(char));
        }
        close(pipefd1[0]);
        exit(EXIT_SUCCESS);
    }else{
        if(pipe(pipefd2) < 0){
            perror("pipe");
            exit(EXIT_FAILURE);
        }
        if((proc = fork()) == 0){
            close(pipefd2[0]);
            for(int i=4; i<=6; i++){
                char x[11];
                strcpy(x,argv[i]);
                write(pipefd2[1], &x, 10*sizeof(char));
            }
            close(pipefd2[0]);
            exit(EXIT_SUCCESS);
        }else{
            close(pipefd1[1]);
            close(pipefd2[1]);
            for(int i=0; i<3; i++){
                char x[11], y[11];
                read(pipefd1[0], &x, 10*sizeof(char));
                read(pipefd2[0], &y, 10*sizeof(char));
                printf("Ho letto: %s\n", x);
                printf("Ho letto: %s\n", y);
            }
            close(pipefd1[0]);
            close(pipefd2[0]);
            wait(NULL);
            wait(NULL);
            exit(EXIT_SUCCESS);
        }
    }
    return 0;
}