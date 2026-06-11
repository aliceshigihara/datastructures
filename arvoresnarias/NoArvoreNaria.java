public class NoArvoreNaria {
    private String info;
    private NoArvoreNaria prim;
    private NoArvoreNaria prox;

    public NoArvoreNaria(String info){
        this.info = info;
        this.prim = null;
        this.prox = null;
    }

    public String getInfo(){
        return info;
    }

    public void setInfo(String info){
        this.info = info;
    }

    public NoArvoreNaria getPrim(){
        return prim;
    }

    public void setPrim(NoArvoreNaria prim){
        this.prim = prim;
    }

    public NoArvoreNaria getProx(){
        return prox;
    }

    public void setProx(NoArvoreNaria prox){
        this.prox = prox;
    }
}
