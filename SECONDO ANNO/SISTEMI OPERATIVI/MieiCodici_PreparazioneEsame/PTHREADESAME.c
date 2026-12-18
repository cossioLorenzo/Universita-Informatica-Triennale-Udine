#include <stdio.h>
#include <stdlib.h>
#include <unistd.h>
#include <pthread.h>
#include <stdint.h>
#define n 10
//max contiene indice del max valore trovato (inizializzato al primo elemento)
int max = 0;
//si pone di default 100
//variabile globale degli interi
int input[n] = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
int k = 4;
/*
void *massimo(void* arg){
    int *x = (int*) arg;
    if(input[*x] > input[max]){
        max = *x;
    }
    pthread_exit(NULL);
}
int main(){
    pthread_t tid;
    for(int i=1; i < n; i++){
        //non si è gestito il caso la create non funzionasse (non importa)
        pthread_create(&tid, NULL, massimo, (void*) &i);
        pthread_join(tid,NULL); //faccio il join cosi ho mutua esclusione dei pthread. prima di iniziare un pthread successivo, ho già terminato il precedente
    }
    printf("Il massimo valore è in posizione %d ed ha valore %d", max, input[max]);
    exit(0);
}

*/
void *massimo(void* arg){
    int x = (int) arg;
    int size = n/k;

    pthread_exit(NULL);
}
int main(){
    pthread_t tid[k];
    for(int i=0; i<k; i++){
        pthread_create(tid+i,NULL,massimo,(void*)i);
    }
    for(int i=0; i<k; i++){
        pthread_join(tid+i,NULL);
    }
}