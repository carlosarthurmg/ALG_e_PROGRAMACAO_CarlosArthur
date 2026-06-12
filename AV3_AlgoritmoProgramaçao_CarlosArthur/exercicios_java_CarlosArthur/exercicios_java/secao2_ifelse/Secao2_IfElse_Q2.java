import java.util.Scanner;

public class Secao2_IfElse_Q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o primeiro número: ");
        double a = sc.nextDouble();
        System.out.print("Digite o segundo número: ");
        double b = sc.nextDouble();

        if (a > b) {
            System.out.println("O primeiro número (" + a + ") é maior.");
        } else if (b > a) {
            System.out.println("O segundo número (" + b + ") é maior.");
        } else {
            System.out.println("Os números são iguais.");
        }

        sc.close();
    }
}
