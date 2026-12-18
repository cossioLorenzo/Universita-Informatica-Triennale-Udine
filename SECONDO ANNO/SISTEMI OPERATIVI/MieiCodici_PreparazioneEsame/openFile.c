#include <stdio.h>
#include <stdlib.h>
#include <fcntl.h>
#include <string.h>
#include <errno.h>
#include <unistd.h>

int main(int argc, char *argv[]) {
    char filename[200] = "miofile67.txt";
    int fd;

    if (argc > 1) {
        strcpy(filename, argv[1]);
    }

    fd = open(filename, O_CREAT | O_EXCL, 0600);

    if (fd == -1) {
        if (errno == EEXIST) {
            printf("Il file %s esiste\n", filename);
        } else {
            printf("Errore nella apertura di %s\n", filename);
            perror("");
        }
    } else {
        printf("File %s aperto fd:%d\n", filename, fd);
        close(fd);
    }

    return 0;
}
