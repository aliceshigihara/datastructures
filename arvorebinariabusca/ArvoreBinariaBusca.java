public class ArvoreBinariaBusca{
    private NoArvoreBusca raiz;

    public ArvoreBinariaBusca(){
        this.raiz = null;
    }

    public boolean vazia(){
        return raiz == null;
    }

    public NoArvoreBusca busca(int v){
        return busca(raiz, v);
    }

    //metodo recursivo auxiliar
    private NoArvoreBusca busca(NoArvoreBusca no, int v){
        if(no == null){
            return null;
        }
        else {
            if(v < no.getInfo()){
                return busca(no.getEsq(), v);
            } else {
                if(v > no.getInfo()){
                    return busca(no.getDir(),v);
                } else{
                    return no;
                }
            }
        }
    }

    public void insere(int v){
        raiz = insere(raiz, v);
    }

    //metodo recursivo auxiliar
    private NoArvoreBusca insere(NoArvoreBusca no, int v){
        if(no == null){
            return new NoArvoreBusca(v);
        }

        if(v < no.getInfo()){
            no.setEsq(insere(no.getEsq(), v));
        } else {
            no.setDir(insere(no.getDir(), v));
        }

        return no;
    }

    public void retira(int v){
        raiz = retira(raiz, v);
    }

    private NoArvoreBusca retira(NoArvoreBusca no, int v){
        if(no == null){
            return null;
        } else{
            if(v < no.getInfo()){
                no.setEsq(retira(no.getEsq(),v));
            } else {
                if(v > no.getInfo()){
                    no.setDir(retira(no.getDir(), v));
                } else{
                    if(no.getEsq() == null && no.getDir() == null){
                        no = null;
                    } else{
                        if(no.getEsq() == null){
                            no = no.getDir();
                        } else{
                            if(no.getDir() == null){
                                no = no.getEsq();
                            } else{
                                NoArvoreBusca p = no.getEsq();
                                while(p.getDir() != null){
                                    p = p.getDir();
                                }
                                no.setInfo(p.getInfo());
                                p.setInfo(v);
                                no.setEsq(retira(no.getEsq(), v));
                            }
                        }
                    }
                }
            }
        }

        return no;
    }

    public boolean pertence(int v){
        return busca(v) != null;
    }

    public int numNos(){
        return numNos(raiz);
    }

    private int numNos(NoArvoreBusca no){
        if(no == null){
            return 0;
        }
        return 1 + numNos(no.getEsq()) + numNos(no.getDir());
    }

    public int folhas(){
        return folhas(raiz);
    }

    private int folhas(NoArvoreBusca no){
        if (no == null){
            return 0;
        }
        if (no.getEsq() == null && no.getDir() == null){
            return 1;
        }
        return folhas(no.getEsq()) + folhas(no.getDir());
    }

    public int altura() {
        return altura(raiz);
    }

    private int altura(NoArvoreBusca no){
        if (no == null){
            return -1;
        }
        int alturaEsq = altura(no.getEsq());
        int alturaDir = altura(no.getDir());

        if (alturaEsq > alturaDir) {
            return 1 + alturaEsq;
        } else {
            return 1 + alturaDir;
        }
    }

    @Override
    public String toString() {
        return toString(raiz).trim();
    }

    public String toStringDecrescente() {
        return toStringDecrescente(raiz).trim();
    }

    private String toString(NoArvoreBusca no) {
        if (no == null) {
            return "";
        }
        return toString(no.getEsq()) + no.getInfo() + " " + toString(no.getDir());
    }

    private String toStringDecrescente(NoArvoreBusca no) {
        if (no == null) {
            return "";
        }
        return toStringDecrescente(no.getDir()) + no.getInfo() + " " + toStringDecrescente(no.getEsq());
    }
}
