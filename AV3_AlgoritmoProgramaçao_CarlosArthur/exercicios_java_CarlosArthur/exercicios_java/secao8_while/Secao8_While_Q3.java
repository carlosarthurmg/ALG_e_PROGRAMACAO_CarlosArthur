import java.util.Scanner;

public class Secao8_While_Q3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero;

        System.out.println("Digite números (0 para encerrar):");
        while ((numero = sc.nextInt()) != 0) {
            System.out.println("Você digitou: " + numero);
        }

        System.out.println("Programa encerrado.");
        sc.close();
    }
}
