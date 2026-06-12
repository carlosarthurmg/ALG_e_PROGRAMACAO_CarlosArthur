import java.util.ArrayList;
import java.util.Scanner;

public class DesafioFinal_SistemaNumeros {

    static ArrayList<Double> numeros = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao;

        do {
            exibirMenu();
            opcao = lerOpcao();

            switch (opcao) {
                case 1:
                    cadastrarNumero();
                    break;
                case 2:
                    exibirSoma();
                    break;
                case 3:
                    exibirMedia();
                    break;
                case 0:
                    System.out.println("\nEncerrando o programa. Até logo!");
                    break;
                default:
                    System.out.println("Opção inválida! Escolha entre 0 e 3.");
            }

        } while (opcao != 0);

        sc.close();
    }

    static void exibirMenu() {
        System.out.println("\n=============================");
        System.out.println("   SISTEMA DE NÚMEROS");
        System.out.println("=============================");
        System.out.println("1 - Cadastrar número");
        System.out.println("2 - Exibir soma");
        System.out.println("3 - Exibir média");
        System.out.println("0 - Encerrar");
        System.out.println("-----------------------------");
        System.out.print("Escolha uma opção: ");
    }

    static int lerOpcao() {
        while (!sc.hasNextInt()) {
            System.out.print("Entrada inválida! Digite um número inteiro: ");
            sc.next();
        }
        return sc.nextInt();
    }

    static void cadastrarNumero() {
        System.out.print("Digite um número para cadastrar: ");

        while (!sc.hasNextDouble()) {
            System.out.print("Entrada inválida! Digite um número válido: ");
            sc.next();
        }

        double numero = sc.nextDouble();
        numeros.add(numero);
        System.out.println("Número " + numero + " cadastrado com sucesso!");
        System.out.println("Total de números cadastrados: " + numeros.size());
    }

    static void exibirSoma() {
        if (numeros.isEmpty()) {
            System.out.println("Nenhum número cadastrado ainda.");
            return;
        }

        double soma = 0;
        for (double n : numeros) {
            soma += n;
        }

        System.out.println("Números cadastrados: " + numeros);
        System.out.println("Soma total: " + soma);
    }

    static void exibirMedia() {
        if (numeros.isEmpty()) {
            System.out.println("Nenhum número cadastrado ainda.");
            return;
        }

        double soma = 0;
        for (double n : numeros) {
            soma += n;
        }

        double media = soma / numeros.size();
        System.out.println("Quantidade de números: " + numeros.size());
        System.out.printf("Média: %.2f%n", media);

        // Uso de continue: exibe apenas números acima da média
        System.out.println("Números acima da média:");
        boolean encontrou = false;
        for (double n : numeros) {
            if (n <= media) {
                continue;
            }
            System.out.print(n + " ");
            encontrou = true;
        }
        if (!encontrou) {
            System.out.print("Nenhum.");
        }
        System.out.println();
    }
}
