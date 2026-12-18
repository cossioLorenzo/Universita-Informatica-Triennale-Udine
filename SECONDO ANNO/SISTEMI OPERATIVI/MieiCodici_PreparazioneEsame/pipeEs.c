#include <sys/wait.h>
#include <stdio.h>
#include <stdlib.h>
#include <unistd.h>
#include <string.h>

int main(int argc, char* argv[]) {
    // Controllo che ci siano abbastanza argomenti (almeno 6 + nome programma)
    if (argc < 7) {
        fprintf(stderr, "Uso: %s s1 s2 s3 s4 s5 s6\n", argv[0]);
        return 1;
    }

    int fd1[2], fd2[2];
    pipe(fd1);
    pipe(fd2);

    // --- FIGLIO 1 ---
    if (fork() == 0) {
        close(fd1[0]); // Chiudo lettura pipe 1
        close(fd2[0]); // Chiudo tutto della pipe 2
        close(fd2[1]);

        for (int i = 1; i <= 3; i++) {
            char msg[11] = {0}; // Buffer di 10 + terminatore
            strncpy(msg, argv[i], 10);
            write(fd1[1], msg, 10);
        }
        close(fd1[1]);
        exit(EXIT_SUCCESS);
    }

    // --- FIGLIO 2 ---
    if (fork() == 0) {
        close(fd2[0]); // Chiudo lettura pipe 2
        close(fd1[0]); // Chiudo tutto della pipe 1
        close(fd1[1]);

        for (int i = 4; i <= 6; i++) {
            char msg[11] = {0};
            strncpy(msg, argv[i], 10);
            write(fd2[1], msg, 10);
        }
        close(fd2[1]);
        exit(EXIT_SUCCESS);
    }

    // --- PADRE ---
    // Chiude i lati di scrittura, altrimenti le read non finiscono mai
    close(fd1[1]);
    close(fd2[1]);

    char buffer[11];
    buffer[10] = '\0'; // Assicuro il terminatore per la printf

    printf("Messaggi dal Figlio 1:\n");
    while (read(fd1[0], buffer, 10) > 0) {
        printf("- %s\n", buffer);
    }

    printf("\nMessaggi dal Figlio 2:\n");
    while (read(fd2[0], buffer, 10) > 0) {
        printf("- %s\n", buffer);
    }

    close(fd1[0]);
    close(fd2[0]);
    
    // Attende i figli come richiesto
    wait(NULL);
    wait(NULL);

    printf("\nPadre %d: Pipe rimosse e processi terminati.\n", getpid());
    return 0;
}