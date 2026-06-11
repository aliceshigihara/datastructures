public class Playlist {

    public ListaDupla listaplay;

    public Playlist() {
        listaplay = new ListaDupla();
    }

    public void inserirFinal(String titulo) {
        listaplay.insereFim(titulo);
    }

    public void inserirPosEsp(String titulo, int posicao) {
        int tam = listaplay.comprimento();
        if (posicao < 1 || posicao > tam + 1) {
            return;
        }
        if (posicao == 1) {
            listaplay.insere(titulo);
            return;
        }
        if (posicao == tam + 1) {
            listaplay.insereFim(titulo);
            return;
        }

        NoListaDupla p = listaplay.getHead();
        for (int i = 1; i < posicao - 1; i++) {
            p = p.getProx();
        }

        NoListaDupla novo = new NoListaDupla(titulo);
        NoListaDupla proximo = p.getProx();

        novo.setProx(proximo);
        novo.setAnt(p);
        p.setProx(novo);
        if (proximo != null) {
            proximo.setAnt(novo);
        }
    }

    public void removerTitulo(String titulo) {
        listaplay.retira(titulo);
    }

    public void removePosicao(int posicao) {
        if (posicao < 1 || posicao > listaplay.comprimento()) {
            System.out.println("Invalido");
            return;
        }
        NoListaDupla p = listaplay.getHead();
        for (int i = 1; i < posicao; i++) {
            p = p.getProx();
        }
        listaplay.retira(p.getInfo());
    }

    public void mover(String titulo, int nposicao) {
        removerTitulo(titulo);
        inserirPosEsp(titulo, nposicao);
    }

    public void imprimirPlaylist() {
        NoListaDupla p = listaplay.getHead();
        int pos = 1;
        while (p != null) {
            System.out.println(pos + " " + p.getInfo());
            pos++;
            p = p.getProx();
        }
    }
}
