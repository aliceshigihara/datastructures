#include <stdio.h>
#include <stdlib.h>
#include "fila.h"

Fila *fila_cria(int tam){
    Fila *f = (Fila *)malloc(sizeof(Fila));
    if (f == NULL){
        printf("erro ao alocar memoria");
        exit(1);
    }

    f -> tam = tam;
    f -> n = 0;
    f -> ini = 0;
    f -> vet = (int *)malloc(tam *sizeof(int));

    if (f -> vet == NULL){
        printf("erro ao alocar memoria");
        free(f);
        exit(1);
    }

    return f;

}

void fila_enqueue(Fila *f, int v){
    if (f -> n == f->tam){
        printf("fila cheia");
        exit(1);
    }

    int fim = (f -> ini + f -> n) % f -> tam;
    f -> vet[fim] = v;
    f -> n++;
}

int fila_dequeue(Fila *f){
    if (f->n == 0){
        printf("fila vazia");
        exit(1);
    }

    int v = f -> vet[f -> ini];
    f -> ini = (f -> ini + 1) % f -> tam;
    f -> n--;

    return v;
}

int fila_vazia(Fila *f){
    return (f -> n == 0);
}

void fila_imprime(Fila *f){
    if (f -> n == 0){
        printf("vazio");
        return;
    }

    printf(" ");
    for(int i = 0; i < f -> n; i++){
        int x = (f -> ini + i) % f -> tam;
        printf("%d ", f ->vet[x]);
    }
}

void fila_reset(Fila *f){
    f -> ini = 0;
    f -> n = 0;
}

Fila *fila_concatena(Fila *f1, Fila *f2){
    int tam_total = f1 -> n + f2 -> n;
    Fila *f3 = fila_cria(tam_total);

    for(int i = 0; i < f1 -> n; i++){
        int x = (f1 -> ini + i) % f1 -> tam;
        fila_enqueue(f3, f1 -> vet[x]);
    }

    for(int i = 0; i < f2 -> n; i++){
        int x = (f2 -> ini + i) % f2 -> tam;
        fila_enqueue(f3, f2 -> vet[x]);
    }

    return f3;
}

Fila *fila_merge(Fila *f1, Fila *f2){
    int tam_total = f1 -> n + f2 -> n;
    Fila *f3 = fila_cria(tam_total);

    int max_n = (f1 -> n > f2 -> n) ? f1 -> n : f2 -> n;

    for(int i = 0; i < max_n; i++){
        if (i < f1 -> n){
            int x = (f1 -> ini + i) % f1 -> tam;
            fila_enqueue(f3, f1 -> vet[x]);
        }

        if (i < f2 -> n){
            int x = (f2 -> ini + i) % f2 -> tam;
            fila_enqueue(f3, f2 -> vet[x]);
        }
    }

    return f3;
}

void fila_libera(Fila *f){
    free(f -> vet);
    free(f);
}
