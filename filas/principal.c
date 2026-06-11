#include <stdio.h>
#include "fila.h"

void fila(){
    printf("!mostrar fila!");
    Fila *f1 = fila_cria(8);
    Fila *f2 = fila_cria(8);

    printf("inserindo elementos na fila f1");
    fila_enqueue(f1,7);
    fila_enqueue(f1,3);
    fila_enqueue(f1,2);
    fila_imprime(f1);

    printf("inserindo elementos na fila f2");
    fila_enqueue(f2,4);
    fila_enqueue(f2,10);
    fila_enqueue(f2,5);
    fila_enqueue(f2,1);
    fila_imprime(f2);

    printf("concatenando");
    Fila *f3 = fila_concatena(f1,f2);
    printf("f3 concatenando f1 e f2");
    fila_imprime(f3);

    printf("merge");
    Fila *f4 = fila_merge(f1,f2);
    printf("f4 merge de f1 e f2");
    fila_imprime(f4);

    printf("f1 e f2 nao foram alteradas");
    fila_imprime(f1);
    fila_imprime(f2);

    printf("reset de f3");
    fila_reset(f3);
    fila_imprime(f3);

    fila_libera(f1);
    fila_libera(f2);
    fila_libera(f3);
    fila_libera(f4);
    printf("\n");
}

void atend_senha(){
    printf("atendimendo por senha\n");
    int cap = 5;
    printf("capacidade da fila: %d\n", cap);
    Fila *atendimento = fila_cria(cap);

    printf("senhas: 101,102,103,104,105\n");
    fila_enqueue(atendimento,101);
    fila_enqueue(atendimento,102);
    fila_enqueue(atendimento,103);
    fila_enqueue(atendimento,104);
    fila_enqueue(atendimento,105);
    printf("fila atual: ");
    fila_imprime(atendimento);

    printf("\natender a senha\n");
    int sa = fila_dequeue(atendimento);
    printf("senha atual: %d\n", sa);
    printf("fila atual: ");
    fila_imprime(atendimento);

    printf("\nchega senha 106\n");
    fila_enqueue(atendimento,106);
    printf("fila atual: ");
    fila_imprime(atendimento);

    printf("\nfila atual: ");
    fila_imprime(atendimento);

    printf("\nreiniciando o atendimento");
    fila_reset(atendimento);
    printf("\nfila atual: ");
    fila_imprime(atendimento);

    printf("\nver cap. max.");
    printf("\n5 senhas novas: 201, 202, 203, 204, 205");
    fila_enqueue(atendimento,201);
    fila_enqueue(atendimento,202);
    fila_enqueue(atendimento,203);
    fila_enqueue(atendimento,204);
    fila_enqueue(atendimento,205);
    fila_imprime(atendimento);

    printf("\ninserir senha 206 (causa fila cheia)\n");
    fila_enqueue(atendimento,206);
    // espera-se q o progama aborte sozinho
}

int main(){
    fila();
    printf("\n---\n");
    atend_senha();
}
