import java.util.Scanner;

public class Secao9_DoWhile_Q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1 - Opção A");
            System.out.println("2 - Opção B");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();

            switch (opcao) {
                case 1: System.out.println("Você escolheu a Opção A."); break;
                case 2: System.out.println("Você escolheu a Opção B."); break;
                case 0: System.out.println("Saindo..."); break;
                default: System.out.println("Opção inválida!");
            }
        } while (opcao != 0);

        sc.close();
    }
}
