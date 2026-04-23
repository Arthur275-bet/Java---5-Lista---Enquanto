package lista5enquanto;

public class bloco2ativ4 {
    public static void main(String[] args) {
        int numero = 1;
        int soma = 0;
        while (numero <= 50) {
            if (numero % 2 == 0) {
                soma = soma + numero;
            }  numero = numero + 1;
            System.out.println("soma: " +soma);
        }
    }
}