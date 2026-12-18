#include <stdio.h>
#include <stdlib.h>
#include <unistd.h>
#include <sys/types.h>

int main(){
    pid_t r = (fork() && fork()) || fork();
    if(r){printf("A\n");}
    else{printf("B\n"); }
    exit(0);
}