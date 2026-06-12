import java.util.Scanner;

public class Secao10_Break_Q3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite números (negativo para parar):");

        while (true) {
            System.out.print("Número: ");
            int numero = sc.nextInt();
            if (numero < 0) {
                System.out.println("Número negativo detectado. Encerrando com break.");
                break;
            }
            System.out.println("Você digitou: " + numero);
        }

        sc.close();
    }
}
