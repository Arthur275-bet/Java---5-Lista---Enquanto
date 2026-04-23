package lista5enquanto;

import java.util.Scanner;

public class bloco2ativ2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner((System.in));
        int numero = 1;
        int soma = 0;
        int n;
        System.out.println("Digite um número");
        n = sc.nextInt();
        while (numero <= n) {
            soma = soma + numero;
            numero = numero + 1;
            System.out.println("Soma: " + soma);
        }
    }
}