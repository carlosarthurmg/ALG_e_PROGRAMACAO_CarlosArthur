import java.util.Scanner;

public class Secao1_If_Q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número inteiro: ");
        int numero = sc.nextInt();

        if (numero > 0) {
            System.out.println("O número é positivo.");
        }

        sc.close();
    }
}
