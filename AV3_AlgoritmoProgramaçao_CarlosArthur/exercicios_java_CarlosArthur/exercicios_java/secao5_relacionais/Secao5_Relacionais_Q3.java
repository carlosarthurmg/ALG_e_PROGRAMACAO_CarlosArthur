import java.util.Scanner;

public class Secao5_Relacionais_Q3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite a primeira idade: ");
        int idade1 = sc.nextInt();
        System.out.print("Digite a segunda idade: ");
        int idade2 = sc.nextInt();

        if (idade1 < idade2) {
            System.out.println("A primeira idade (" + idade1 + ") é menor.");
        } else if (idade2 < idade1) {
            System.out.println("A segunda idade (" + idade2 + ") é menor.");
        } else {
            System.out.println("As idades são iguais.");
        }

        sc.close();
    }
}
