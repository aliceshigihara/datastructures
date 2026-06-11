package lista_encadeada.recursividade;

import java.util.Scanner;

public class fatorial {
    Scanner sc = new Scanner(System.in);

    static int funcfatorial(int n){
        if (n == 0){
            return 1; 
        }

        return n * funcfatorial(n - 1);
    }
    public static void main(String[] args) {

        System.out.println(funcfatorial(5));
    }
}
