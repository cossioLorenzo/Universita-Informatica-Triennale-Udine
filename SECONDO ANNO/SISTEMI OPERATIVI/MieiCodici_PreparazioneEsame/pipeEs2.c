#include <sys/wait.h>
#include <stdio.h>
#include <stdlib.h>
#include <unistd.h>
#include <string.h>

int main(int argc, char* argv[]){
    if(argc < 2){
        printf("too few arguments");
        return 1;
    }
    //pid_t proc;
    int fd1[2], fd2[2];
    pipe(fd1);
    pipe(fd2);
    if(fork() == 0){
        close(fd2[0]);
        close(fd1[1]);
        char buf[11],buf2[11];
        read(fd1[0],buf,10);
        close(fd1[0]);
        int x =strlen(buf);
        for(int i=0;i<x;i++){
            buf2[i] = buf[x-i-1];
        }
        buf2[x] ='\0';
        write(fd2[1], buf2, 10);
        close(fd2[1]);
        exit(EXIT_SUCCESS);
    }else{
        close(fd2[1]);
        close(fd1[0]);
        char str[11];
        strncpy(str, argv[1], 10*sizeof(char));
        write(fd1[1], str, 10);
        close(fd1[1]);
        while(read(fd2[0], str, 10) > 0){
            printf("Sono il padre e ho ricevuto la stringa: %s\n", str);
        }
        close(fd2[0]);
        wait(NULL);

    }
    return 0;
}