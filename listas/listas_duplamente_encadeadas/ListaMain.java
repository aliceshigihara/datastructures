public class ListaMain {

    public static void main(String[] args) {
        ListaDupla l1 = new ListaDupla();
        Playlist playlist = new Playlist();

        l1.insere("Cenoura");
        l1.insere("Batata");
        l1.insere("Abóbora");

        NoListaDupla acharElemento = l1.busca("Abóbora");
        System.out.println(acharElemento != null ? "Achei" : "Não achei.");

        System.out.println("tamanho " + l1.comprimento());

        l1.retira("Batata");
        System.out.println("tamanho apos retira() " + l1.comprimento());

        NoListaDupla acharElemento1 = l1.busca("Batata");
        System.out.println(acharElemento1 != null ? "Achei" : "Não achei.");

        l1.libera();
        System.out.println("Vazio? " + l1.vazia());

        System.out.println("-----------------------------\n");

        playlist.inserirFinal("This Is For");
        playlist.inserirFinal("Stone Cold");
        playlist.inserirFinal("3005");
        playlist.inserirFinal("Hurt You");

        playlist.imprimirPlaylist();

        System.out.println("Movendo Hurt You para a posição 2\n");
        playlist.mover("Hurt You", 2);
        System.out.println(
            "Tamanho após mover: " + playlist.listaplay.comprimento()
        );
        playlist.imprimirPlaylist();

        System.out.println("Removendo posicao 3\n");
        playlist.removePosicao(3);
        playlist.imprimirPlaylist();

        System.out.println("Inserindo na posicao 3\n");
        playlist.inserirPosEsp("Just Keep Watching", 3);
        playlist.imprimirPlaylist();
    }
}
