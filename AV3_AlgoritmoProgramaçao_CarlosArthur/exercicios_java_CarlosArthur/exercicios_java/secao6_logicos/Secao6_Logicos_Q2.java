import java.util.Scanner;

public class Secao6_Logicos_Q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String usuarioCorreto = "admin";
        String senhaCorreta   = "1234";

        System.out.print("Digite o usuário: ");
        String usuario = sc.next();
        System.out.print("Digite a senha: ");
        String senha = sc.next();

        if (usuario.equals(usuarioCorreto) || senha.equals(senhaCorreta)) {
            System.out.println("Acesso permitido!");
        } else {
            System.out.println("Acesso negado!");
        }

        sc.close();
    }
}
