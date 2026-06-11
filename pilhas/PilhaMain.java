//a calculadora precisa digitar um valor/operador de cada vez ao inves de tudo em uma linha
// desse jeito ela vai mostrar o topo atual e vai calcular quando voce digitar o operador]
// exemplo:
/*
-> 2
-> topo: 2
-> 2
-> topo: 2
-> +
-> topo: 4
*/

import java.util.Scanner;

public class PilhaMain {
    public static void main(String[] args) throws Exception {
        Calc calc = new Calc();
        Pilha pilha = new Pilha();
        Scanner sc = new Scanner(System.in);

        pilha.push(3.5f);
        pilha.push(7.12f);
        pilha.push(4.0f);

        System.out.println("topo: " + pilha.top());
        System.out.println("pop: " + pilha.pop());
        System.out.println("topo: " + pilha.top());
        System.out.println("ta vazio? " + pilha.vazia());
        pilha.libera();
        System.out.println("ta vazio? " + pilha.vazia());

        calc.operando(3);
        calc.operando(4);
        calc.operador('+');
        calc.operando(2);
        calc.operador('*');
        calc.operando(5);
        calc.operador('/');

        calc.libera();

        System.out.println("\n-------");
        System.out.println("calcuadora");
        System.out.println("digite um numero, um operador ou q para sair");

        while (true) {
            System.out.println("-> ");
            String input = sc.nextLine().trim();

            if (input.equals("q")){
                System.out.println("quit.");
                calc.libera();
                break;
            }

            if (input.equals("+") || input.equals("-") || input.equals("*") || input.equals("/")){
                calc.operador(input.charAt(0));
                continue;
            }

            try {
                float v = Float.parseFloat(input);
                calc.operando(v);
            } catch (NumberFormatException e) {
                System.out.println("input invalido");
            }
        }

        sc.close();
    }
}
