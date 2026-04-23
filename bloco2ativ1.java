package lista5enquanto;

public class bloco2ativ1 {
    public static void main(String[] args) {
        int numero = 1;
        int soma = 0;
        while (numero <= 10) {
            soma = soma + numero;
            numero = numero + 1;
            System.out.println("Soma: " +soma);
        }
    }
}
