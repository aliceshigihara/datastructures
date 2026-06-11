public class ArvoreNaria{
    private NoArvoreNaria raiz;

    public ArvoreNaria(){
        this.raiz = null;
    }

    public void defineRaiz(NoArvoreNaria r){
        this.raiz = r;
    }

    public void insereFilho(NoArvoreNaria pai, NoArvoreNaria filho) {
        if (pai == null || filho == null)
        return;

        filho.setProx(pai.getPrim());
        pai.setPrim(filho);
    }

    public boolean vazia(){
        return raiz == null;
    }

    public boolean pertence(NoArvoreNaria no, String v){
        if (no == null){
            return false;
        }

        if (no.getInfo().equals(v)){
            return true;
        }

        NoArvoreNaria p = no.getPrim();
        while (p != null) {
            if (pertence(p, v)) {
                return true;
            }
            p = p.getProx();
        }

        return false;
    }

    public int numNos() {
        return numNosRec(raiz);
    }

    private int numNosRec(NoArvoreNaria no) {
        if (no == null) return 0;
        return 1 + numNosRec(no.getPrim()) + numNosRec(no.getProx());
    }

    public int folhas() {
        return folhasRec(raiz);
    }

    private int folhasRec(NoArvoreNaria no) {
        if (no == null) return 0;
        int total = (no.getPrim() == null) ? 1 : 0;
        return total + folhasRec(no.getPrim()) + folhasRec(no.getProx());
    }

    public int altura(NoArvoreNaria no){
        if (no == null){
            return 0;
        }

        int hmax = -1;
        NoArvoreNaria p = no.getPrim();
        while(p != null){
            int h = altura(p);
            if (h > hmax){
                hmax = h;
            }
            p = p.getProx();
        }
        return hmax + 1;
    }

    public boolean igualArvore(ArvoreNaria a) {
        if (a == null){
            return false;
        }

        return igualRec(this.raiz, a.raiz);

    }

    private boolean igualRec(NoArvoreNaria n1, NoArvoreNaria n2) {
        if (n1 == null && n2 == null){
            return true;
        }
        if (n1 == null || n2 == null){
            return false;
        }

        if (!n1.getInfo().equals(n2.getInfo())){
            return false;
        }

        return igualRec(n1.getPrim(), n2.getPrim()) && igualRec(n1.getProx(), n2.getProx());
    }

    public String imprimeAux(NoArvoreNaria no, int nivel) {
        if (no == null) {
            return "";
        }

        StringBuilder s = new StringBuilder();

        for (int i = 0; i < nivel; i++) {
            s.append("  ");
        }
        s.append("<").append(no.getInfo()).append(">\n");

        s.append(imprimeAux(no.getPrim(), nivel + 1));
        s.append(imprimeAux(no.getProx(), nivel));

        return s.toString();
    }

    @Override
    public String toString() {
        return imprimeAux(raiz, 0);
    }
}
