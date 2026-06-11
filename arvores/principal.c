#include <stdio.h>
#include <stdlib.h>
#include "ArvoreBinaria.h"

int main(void) {
    ArvoreBinaria *copa, *copa2;
    NoArvoreBinaria *brasil, *argentina, *franca, *japao;
    NoArvoreBinaria *semi1, *semi2, *final;

    copa = ab_cria();

    brasil    = ab_cria_no("Brasil",      NULL,  NULL);
    argentina = ab_cria_no("Argentina",   NULL,  NULL);
    franca    = ab_cria_no("Franca",      NULL,  NULL);
    japao  = ab_cria_no("Japao",    NULL,  NULL);

    semi1 = ab_cria_no("Semifinal 1", brasil,    argentina);
    semi2 = ab_cria_no("Semifinal 2", franca,    japao);
    final = ab_cria_no("Final",       semi1,     semi2);

    ab_define_raiz(copa, final);

    printf("=== Pre-ordem ===\n");
    ab_imprime_pre(copa);

    printf("\n=== Ordem simetrica ===\n");
    ab_imprime_sim(copa);

    printf("\n=== Pos-ordem ===\n");
    ab_imprime_pos(copa);


    printf("\nTotal de nos:  %d\n", ab_num_nos(copa));
    printf("Total de folhas: %d\n", ab_folhas(copa));
    printf("Altura da arvore: %d\n", ab_altura(copa));

/*pertence*/
    printf("\n'Brasil' pertence? %s\n",
           ab_pertence(copa, "Brasil") ? "Sim" : "Nao");
    printf("'Portugal' pertence? %s\n",
           ab_pertence(copa, "Portugal") ? "Sim" : "Nao");
    printf("'Semifinal 2' pertence? %s\n",
           ab_pertence(copa, "Semifinal 2") ? "Sim" : "Nao");

/*ve se é igual*/
    copa2 = ab_cria();
    ab_define_raiz(copa2,
        ab_cria_no("Final",
            ab_cria_no("Semifinal 1",
                ab_cria_no("Brasil",    NULL, NULL),
                ab_cria_no("Argentina", NULL, NULL)),
            ab_cria_no("Semifinal 2",
                ab_cria_no("Franca",   NULL, NULL),
                ab_cria_no("Japao", NULL, NULL))));

    printf("\nAs duas arvores sao iguais? %s\n",
           ab_igual(copa, copa2) ? "Sim" : "Nao");

    ab_libera(copa);
    ab_libera(copa2);

    return 0;
}
