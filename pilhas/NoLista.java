`public class NoLista {
    private float info;
    private NoLista prox;

    public NoLista(float info){
        this.info = info;
        this.prox = null;
    }

    public float getInfo(){
        return info;
    }

    public void setInfo(float info){
        this.info = info;
    }

    public NoLista getProx(){
        return prox;
    }

    public void setProx(NoLista prox){
        this.prox = prox;
    }
}
