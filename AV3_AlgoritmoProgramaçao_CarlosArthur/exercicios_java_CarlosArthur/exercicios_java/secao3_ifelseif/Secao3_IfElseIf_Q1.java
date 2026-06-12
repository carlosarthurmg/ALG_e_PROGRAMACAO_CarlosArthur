import java.util.Scanner;

public class Secao3_IfElseIf_Q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite a nota (0 a 10): ");
        double nota = sc.nextDouble();

        if (nota >= 9) {
            System.out.println("Conceito A");
        } else if (nota >= 7) {
            System.out.println("Conceito B");
        } else {
            System.out.println("Conceito C");
        }

        sc.close();
    }
}
