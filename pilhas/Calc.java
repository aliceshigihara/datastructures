public class Calc{
    private String formato;
    private Pilha p;

    public Calc(){
        this.formato = "%.2f\n";
        this.p = new Pilha();
    }

public void operando(float v) throws Exception{
    p.push(v);
    System.out.println("topo: " + String.format(formato, p.top()));
}

public void operador(char op) throws Exception{
    float x = p.vazia() ? 0 : p.pop();
    float y = p.vazia() ? 0 : p.pop();
    float resultado = 0;

    switch (op){
        case '+':
            resultado = x + y;
            break;
        case '-':
            resultado = x - y;
            break;
        case '*':
            resultado = x * y;
            break;
        case '/':
        if (y == 0){
            System.out.println("nao pode");
            return;
        }
            resultado = x / y;
            break;
    }

    p.push(resultado);
    System.out.println("topo: " + String.format(formato, p.top()));
}

public void libera(){
    this.p = null;

    }
}
