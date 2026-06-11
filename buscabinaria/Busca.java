public class Busca{

    public int[] criaVetorOrdenado(int n){
        int[] vet = new int[n];
        for(int i = 0; i < n; i++){
            vet[i] = i * 2;
        }

        return vet;
    }

    public void imprimeVetor(int[] vet){
        for (int i = 0; i < vet.length; i++){
            System.out.print(vet[i] + " ");
        }
        System.out.println();
    }

    public ResultadoBusca buscaLinear(int[] vet, int elem){
        int comparacoes = 0;

        for (int i = 0; i < vet.length; i++){
            comparacoes++;
            if(vet[i] == elem){
                return new ResultadoBusca(i, comparacoes);
            }
        }

        return new ResultadoBusca(-1, comparacoes);
    }

    public ResultadoBusca buscaLinearOrdenada(int[] vet, int elem){
        int comparacoes = 0;

        for (int i = 0; i < vet.length; i++){
            comparacoes++;
            if(vet[i] == elem){
                return new ResultadoBusca(i, comparacoes);
            }

            if(vet[i]>elem){
                return new ResultadoBusca(-1,comparacoes);
            }
        }

        return new ResultadoBusca(-1, comparacoes);
    }

    public ResultadoBusca buscaBinaria(int[] vet, int elem){
        int ini = 0;
        int fim = vet.length -1;
        int comparacoes = 0;
// enquanto o fim for maior ou igual ao inicio vai buscando o meio e aumentando as comparacoes
        while(ini<=fim){
            int meio = ini + (fim - ini)/2;
            comparacoes++;

            if(vet[meio] == elem){
                return new ResultadoBusca(meio, comparacoes);
            } else if (elem<vet[meio]){
                fim = meio - 1;
            } else {
                ini = meio + 1;
            }
        }

        return new ResultadoBusca(-1, comparacoes);
    }

    public ResultadoBusca buscaBinariaRecursiva(int[] vet, int elem){
        return buscaBinariaRecursiva(vet, 0,vet.length - 1, elem, 0);
    }

    //metodo auxiliar recursivo pra bsca binaria
    private ResultadoBusca buscaBinariaRecursiva(int[] vet, int ini, int fim, int elem, int comparacoes){
        if (ini > fim){
            return new ResultadoBusca(-1, comparacoes);
        }

        int meio = ini + (fim-ini)/2;
        comparacoes++;
// se o meio do vetor for o elemento que estamos procurando, entao retorna
// se for menor que o meio, continua buscando, se for maior, continua buscando
        if (vet[meio]== elem){
            return new ResultadoBusca(meio, comparacoes);
        } else if (elem < vet[meio]){
            return buscaBinariaRecursiva(vet,ini, meio - 1, elem, comparacoes);
        } else {
            return buscaBinariaRecursiva(vet,meio + 1, fim, elem, comparacoes);
        }
    }
}
