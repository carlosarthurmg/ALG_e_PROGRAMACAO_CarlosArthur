import java.util.Scanner;

public class Secao9_DoWhile_Q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero;

        System.out.println("Digite números positivos (negativo para parar):");
        do {
            System.out.print("Número: ");
            numero = sc.nextInt();
            if (numero >= 0) {
                System.out.println("Número " + numero + " registrado.");
            }
        } while (numero >= 0);

        System.out.println("Número negativo detectado. Encerrando.");
        sc.close();
    }
}
