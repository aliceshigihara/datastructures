public class ListaDupla {

    private NoListaDupla head;

    ListaDupla() {
        this.head = null;
    }

    public NoListaDupla getHead() {
        return head;
    }

    public void insere(String info) {
        NoListaDupla novo = new NoListaDupla(info);
        novo.setInfo(info);
        novo.setProx(head);
        novo.setAnt(null);
        if (head != null) {
            head.setAnt(novo);
        }
        this.head = novo;
    }

    public boolean vazia() {
        if (head == null) {
            return true;
        } else {
            return false;
        }
    }

    public NoListaDupla busca(String v) {
        NoListaDupla p = head;
        while (p != null) {
            if (p.getInfo().equals(v)) {
                return p;
            }
            p = p.getProx();
        }
        return null;
    }

    public int comprimento() {
        int c = 0;
        NoListaDupla p = head;
        while (p != null) {
            c++;
            p = p.getProx();
        }
        return c;
    }

    public NoListaDupla ultimo() {
        if (vazia()) {
            return null;
        }

        NoListaDupla p = head;
        while (p.getProx() != null) {
            p = p.getProx();
        }

        return p;
    }

    public void retira(String v) {
        NoListaDupla ant = null;
        NoListaDupla p = head;
        while (p != null && !p.getInfo().equals(v)) {
            ant = p;
            p = p.getProx();
        }

        if (p == null) {
            return;
        }

        if (p.getAnt() == null) {
            this.head = p.getProx();
            if (this.head != null) {
                this.head.setAnt(null);
            }
        } else {
            p.getAnt().setProx(p.getProx());
            if (p.getProx() != null) {
                p.getProx().setAnt(p.getAnt());
            }
        }

        p.setProx(null);
        p.setAnt(null);
    }

    public void libera() {
        this.head = null;
    }

    public void insereFim(String v) {
        NoListaDupla novo = new NoListaDupla(v);
        novo.setInfo(v);
        novo.setProx(null);
        if (vazia()) {
            head = novo;
        } else {
            NoListaDupla ultimo = ultimo();
            ultimo.setProx(novo);
            novo.setAnt(ultimo);
        }
    }
}
