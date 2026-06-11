public class ResultadoBusca {
    private int indice;
    private int comparacoes;

    public ResultadoBusca(int indice, int comparacoes){
        this.indice = indice;
        this.comparacoes = comparacoes;
    }

    public int getIndice(){
        return indice;
    }

    public int getComparacoes(){
        return comparacoes;
    }
}
