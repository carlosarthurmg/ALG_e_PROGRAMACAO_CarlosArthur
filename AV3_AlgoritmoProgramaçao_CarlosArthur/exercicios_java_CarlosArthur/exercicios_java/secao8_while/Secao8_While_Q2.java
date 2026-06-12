import java.util.Scanner;

public class Secao8_While_Q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String senha = "";

        while (!senha.equals("1234")) {
            System.out.print("Digite a senha: ");
            senha = sc.next();
            if (!senha.equals("1234")) {
                System.out.println("Senha incorreta! Tente novamente.");
            }
        }

        System.out.println("Acesso permitido!");
        sc.close();
    }
}
