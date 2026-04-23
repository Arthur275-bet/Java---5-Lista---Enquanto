package lista5enquanto;

import java.util.Scanner;

public class bloco2ativ3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner((System.in));
        int nota,media;
        int soma = 0;
        int contador = 0;

        while (contador <= 5){
            System.out.println("Digite uma nota: ");
            nota = sc.nextInt();
            soma = soma + nota;
            contador = contador + 1;
            media = soma / 5;
            System.out.println("média: " +media);
        }
    }
}
