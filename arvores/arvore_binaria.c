#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include "ArvoreBinaria.h"

ArvoreBinaria *ab_cria(void){
    ArvoreBinaria *a = (ArvoreBinaria *)malloc(sizeof(ArvoreBinaria));
    a->raiz = NULL;
    return a;
}

NoArvoreBinaria *ab_cria_no(char *v, NoArvoreBinaria *sae, NoArvoreBinaria *sad){
    NoArvoreBinaria *no = (NoArvoreBinaria *)malloc(sizeof(NoArvoreBinaria));
    strcpy(no->info, v);
    no->sae = sae;
    no->sad = sad;
    return no;
}

void ab_define_raiz(ArvoreBinaria *a, NoArvoreBinaria *r){
    a->raiz = r;
}

int ab_vazia(ArvoreBinaria *a){
    return a->raiz == NULL;
}

static int pertence_aux(NoArvoreBinaria *no, char *v){
    if (no == NULL)
        return 0;
    if (strcmp(no->info, v) == 0)
        return 1;
    return pertence_aux(no->sae, v) || pertence_aux(no->sad, v);
}

int ab_pertence(ArvoreBinaria *a, char *v){
    return pertence_aux(a->raiz, v);
}

static int folhas_aux(NoArvoreBinaria *no){
    if (no == NULL)
        return 0;
    if (no->sae == NULL && no->sad == NULL)
        return 1;
    return folhas_aux(no->sae) + folhas_aux(no->sad);
}

int ab_folhas(ArvoreBinaria *a){
    return folhas_aux(a->raiz);
}

static int num_nos_aux(NoArvoreBinaria *no){
    if (no == NULL)
        return 0;
    return 1 + num_nos_aux(no->sae) + num_nos_aux(no->sad);
}

int ab_num_nos(ArvoreBinaria *a){
    return num_nos_aux(a->raiz);
}

static int altura_aux(NoArvoreBinaria *no){
    int he, hd;
    if (no == NULL)
        return -1;
    he = altura_aux(no->sae);
    hd = altura_aux(no->sad);
    return 1 + (he > hd ? he : hd);
}

int ab_altura(ArvoreBinaria *a){
    return altura_aux(a->raiz);
}

static int igual_aux(NoArvoreBinaria *n1, NoArvoreBinaria *n2){
    if (n1 == NULL && n2 == NULL)
        return 1;
    if (n1 == NULL || n2 == NULL)
        return 0;
    if (strcmp(n1->info, n2->info) != 0)
        return 0;
    return igual_aux(n1->sae, n2->sae) && igual_aux(n1->sad, n2->sad);
}

int ab_igual(ArvoreBinaria *a1, ArvoreBinaria *a2){
    return igual_aux(a1->raiz, a2->raiz);
}

static void pre_aux(NoArvoreBinaria *no){
    if (no == NULL)
        return;
    printf("%s\n", no->info);
    pre_aux(no->sae);
    pre_aux(no->sad);
}

void ab_imprime_pre(ArvoreBinaria *a){
    pre_aux(a->raiz);
}

static void sim_aux(NoArvoreBinaria *no){
    if (no == NULL)
        return;
    sim_aux(no->sae);
    printf("%s\n", no->info);
    sim_aux(no->sad);
}

void ab_imprime_sim(ArvoreBinaria *a){
    sim_aux(a->raiz);
}

static void pos_aux(NoArvoreBinaria *no){
    if (no == NULL)
        return;
    pos_aux(no->sae);
    pos_aux(no->sad);
    printf("%s\n", no->info);
}

void ab_imprime_pos(ArvoreBinaria *a){
    pos_aux(a->raiz);
}

static void libera_aux(NoArvoreBinaria *no){
    if (no == NULL)
        return;
    libera_aux(no->sae);
    libera_aux(no->sad);
    free(no);
}

void ab_libera(ArvoreBinaria *a){
    libera_aux(a->raiz);
    free(a);
}
