public class NoListaDupla {

    private String info;
    private NoListaDupla ant;
    private NoListaDupla prox;

    NoListaDupla(String info) {
        this.info = info;
        this.ant = null;
        this.prox = null;
    }

    public String getInfo() {
        return info;
    }

    public void setInfo(String info) {
        this.info = info;
    }

    public NoListaDupla getAnt() {
        return ant;
    }

    public void setAnt(NoListaDupla ant) {
        this.ant = ant;
    }

    public NoListaDupla getProx() {
        return prox;
    }

    public void setProx(NoListaDupla prox) {
        this.prox = prox;
    }
}
