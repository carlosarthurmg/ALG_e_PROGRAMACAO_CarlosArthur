import java.util.Scanner;

public class Secao5_Relacionais_Q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número: ");
        double numero = sc.nextDouble();

        if (numero > 100) {
            System.out.println("O número é maior que 100.");
        } else {
            System.out.println("O número não é maior que 100.");
        }

        sc.close();
    }
}
