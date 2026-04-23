package lista5enquanto;

import java.util.Scanner;

public class bloco1ativ5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner((System.in));
        int limite;
        int numero = 0;
        System.out.println("Digite um número: ");
        limite = sc.nextInt();
        while (numero <= limite) {
            System.out.println(numero);
            numero = numero + 5;
            }
        }
    }
