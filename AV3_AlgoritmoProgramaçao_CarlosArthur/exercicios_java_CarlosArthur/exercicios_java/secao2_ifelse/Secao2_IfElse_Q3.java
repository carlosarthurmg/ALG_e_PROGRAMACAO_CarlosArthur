import java.util.Scanner;

public class Secao2_IfElse_Q3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String senhaCorreta = "java123";

        System.out.print("Digite sua senha: ");
        String senha = sc.next();

        if (senha.equals(senhaCorreta)) {
            System.out.println("Senha correta! Acesso permitido.");
        } else {
            System.out.println("Senha incorreta! Acesso negado.");
        }

        sc.close();
    }
}
