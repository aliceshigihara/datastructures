public class ArvoreBuscaMain {
    public static void main(String[] args) {
        ArvoreBinariaBusca arvore = new ArvoreBinariaBusca();

        int[] codigos = {50, 30, 70, 20, 40, 60, 80, 35, 45, 55, 65, 75, 85, 10, 25};

        System.out.println("vazio? " + arvore.vazia());

        for (int codigo : codigos) {
            arvore.insere(codigo);
        }

        System.out.println("\napós inserções:");
        System.out.println("vazio? " + arvore.vazia());
        System.out.println("em ordem crescente: " + arvore.toString());
        System.out.println("em ordem decrescente: " + arvore.toStringDecrescente());

        System.out.println("\nbusca de códigos existentes:");
        int[] existentes = {50, 35, 85};
        for (int codigo : existentes) {
            if (arvore.pertence(codigo)) {
                System.out.println("código " + codigo + " encontrado.");
            } else {
                System.out.println("código " + codigo + " nao encontrado.");
            }
        }

        System.out.println("\nbusca de códigos inexistentes:");
        int[] inexistentes = {15, 58, 90};
        for (int codigo : inexistentes) {
            if (arvore.pertence(codigo)) {
                System.out.println("codigo " + codigo + " encontrado.");
            } else {
                System.out.println("código " + codigo + " não encontrado.");
            }
        }

        System.out.println("\ninformações:");
        System.out.println("numero total de nós: " + arvore.numNos());
        System.out.println("qnt de folhas: " + arvore.folhas());
        System.out.println("altura da árvore: " + arvore.altura());

        System.out.println("\nremover nó folha (10):");
        arvore.retira(10);
        System.out.println("ordem crescente: " + arvore.toString());

        System.out.println("\nremover nó com filho (20):");
        arvore.retira(20);
        System.out.println("ordem crescente: " + arvore.toString());

        System.out.println("\nremover nó com dois filhos (70):");
        arvore.retira(70);
        System.out.println("ordem crescente: " + arvore.toString());

    }
}

/* respostas para [questões para análise]

(1) porque a árvore binária de busca tem valores menores na subárvore
esquerda e valores maiores/iguais na direita, então quando fazemos o
percurso [esquerda,raiz,direita] os valores vão estar em ordem crescente.

(2) porque toda vez que há uma comparação, ela elimina metade da árvore
que não tem o valor a ser encontrado.

(3) se ficar desbalanceada ela vai se tornar o pior caso, O(n) por causa
da profundidade da árvore (cresce demais).

(4) o nó que possui dois filhos (50,30,70), porque precisa ter um valor
de substituição, buscar esse valor, fazer a troca de dados e remover o nó
substituto, tudo isso enquanto preserva a ordem da árvore.

*/
