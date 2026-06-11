public class Pilha{

    private NoLista topo;

    public Pilha(){
        this.topo = null;
    }


public void push(float v) throws Exception {
    insereInicio(v);
}

public float pop() throws Exception{
    if (vazia()) throw new Exception("pilha vazia");
    float valor = topo.getInfo();
    topo = topo.getProx();
    return valor;
}

public boolean vazia(){
    return topo == null;
}

public float top() throws Exception{
    if (vazia()) throw new Exception("pilha vazia");
    return topo.getInfo();
}

public void libera(){
    topo = null;
}

public void insereInicio(float v){
    NoLista novo = new NoLista(v);
    novo.setProx(topo);
    topo = novo;
    }
}
