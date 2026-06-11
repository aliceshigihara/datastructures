public class NoArvoreBusca {
    private int info;
    private NoArvoreBusca esq;
    private NoArvoreBusca dir;

    public NoArvoreBusca(int info){
        this.info = info;
        this.esq = null;
        this.dir = null;
    }

    public int getInfo(){
        return info;
    }

    public void setInfo(int info){
        this.info = info;
    }

    public NoArvoreBusca getEsq(){
        return esq;
    }

    public void setEsq(NoArvoreBusca esq){
        this.esq = esq;
    }

    public NoArvoreBusca getDir(){
        return dir;
    }

    public void setDir(NoArvoreBusca dir){
        this.dir = dir;
    }
}
