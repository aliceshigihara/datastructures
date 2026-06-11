public class BuscaMain {
    public static void main(String[] args) {
        Busca busca = new Busca();

        int[] vetPequeno = busca.criaVetorOrdenado(10);
        System.out.println("Vetor pequeno:");
        busca.imprimeVetor(vetPequeno);

        int[] testes = {0, 8, 15};
        for (int elem : testes) {
            ResultadoBusca r1 = busca.buscaLinear(vetPequeno, elem);
            ResultadoBusca r2 = busca.buscaLinearOrdenada(vetPequeno, elem);
            ResultadoBusca r3 = busca.buscaBinaria(vetPequeno, elem);
            ResultadoBusca r4 = busca.buscaBinariaRecursiva(vetPequeno, elem);

            System.out.println("\nElemento: " + elem);
            System.out.println("Linear: indice=" + r1.getIndice() + ", comparacoes=" + r1.getComparacoes());
            System.out.println("Linear Ordenada: indice=" + r2.getIndice() + ", comparacoes=" + r2.getComparacoes());
            System.out.println("Binaria Iterativa: indice=" + r3.getIndice() + ", comparacoes=" + r3.getComparacoes());
            System.out.println("Binaria Recursiva: indice=" + r4.getIndice() + ", comparacoes=" + r4.getComparacoes());
        }

        int[] tamanhos = {10, 100, 1000, 10000, 100000};

        System.out.printf(
            "%-10s %-12s %-10s %-12s %-10s %-12s %-12s %-10s %-12s %-10s %-12s%n",
            "\nTamanho",
            "ElemFinal",
            "Linear",
            "LinearOrd",
            "Binaria",
            "BinariaRec",
            "ElemAusente",
            "Linear",
            "LinearOrd",
            "Binaria",
            "BinariaRec"
        );

        for (int n : tamanhos) {
            int[] vet = busca.criaVetorOrdenado(n);
            int elemFinal = vet[vet.length - 1];
            int elemAusente = elemFinal + 1;

            ResultadoBusca f1 = busca.buscaLinear(vet, elemFinal);
            ResultadoBusca f2 = busca.buscaLinearOrdenada(vet, elemFinal);
            ResultadoBusca f3 = busca.buscaBinaria(vet, elemFinal);
            ResultadoBusca f4 = busca.buscaBinariaRecursiva(vet, elemFinal);

            ResultadoBusca a1 = busca.buscaLinear(vet, elemAusente);
            ResultadoBusca a2 = busca.buscaLinearOrdenada(vet, elemAusente);
            ResultadoBusca a3 = busca.buscaBinaria(vet, elemAusente);
            ResultadoBusca a4 = busca.buscaBinariaRecursiva(vet, elemAusente);

            System.out.printf(
                "%-10d %-12d %-10d %-12d %-10d %-12d %-12d %-10d %-12d %-10d %-12d%n",
                n,
                elemFinal,
                f1.getComparacoes(),
                f2.getComparacoes(),
                f3.getComparacoes(),
                f4.getComparacoes(),
                elemAusente,
                a1.getComparacoes(),
                a2.getComparacoes(),
                a3.getComparacoes(),
                a4.getComparacoes()
            );
        }
    }
}
