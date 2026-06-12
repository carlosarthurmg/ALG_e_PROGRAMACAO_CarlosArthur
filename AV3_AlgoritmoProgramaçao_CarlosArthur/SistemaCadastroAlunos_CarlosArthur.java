import java.util.ArrayList;
import java.util.Scanner;

// ALUNO: CARLOS ARTHUR MORAES GONÇALVES 
// CENTRO UNIVERSITÁRIO SANTO AGOSTINHO - UNIFSA

public class SistemaCadastroAlunos_CarlosArthur {

    // -------------------------------------------------------
    // Classe interna para representar um Aluno
    // -------------------------------------------------------
    static class Aluno {
        int matricula;
        String nome;
        double nota1;
        double nota2;
        double media;
        String situacao;

        Aluno(int matricula, String nome, double nota1, double nota2) {
            this.matricula = matricula;
            this.nome      = nome;
            this.nota1     = nota1;
            this.nota2     = nota2;
            this.media     = (nota1 + nota2) / 2.0;
            this.situacao  = (this.media >= 7.0) ? "Aprovado" : "Reprovado";
        }

        @Override
        public String toString() {
            return String.format(
                "Matrícula: %d | Nome: %-20s | Nota1: %.1f | Nota2: %.1f | Média: %.1f | %s",
                matricula, nome, nota1, nota2, media, situacao
            );
        }
    }

    // -------------------------------------------------------
    // Variáveis globais
    // -------------------------------------------------------
    static ArrayList<Aluno> alunos     = new ArrayList<>();
    static Scanner          sc         = new Scanner(System.in);
    static int              proximaMatricula = 1001;

    // -------------------------------------------------------
    // Métodos do sistema
    // -------------------------------------------------------

    static void exibirMenu() {
        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║     SISTEMA DE CADASTRO DE ALUNOS    ║");
        System.out.println("╠══════════════════════════════════════╣");
        System.out.println("║  1 - Cadastrar aluno                 ║");
        System.out.println("║  2 - Listar todos os alunos          ║");
        System.out.println("║  3 - Buscar aluno por matrícula      ║");
        System.out.println("║  4 - Buscar aluno por nome           ║");
        System.out.println("║  5 - Remover aluno                   ║");
        System.out.println("║  6 - Exibir estatísticas da turma    ║");
        System.out.println("║  0 - Sair                            ║");
        System.out.println("╚══════════════════════════════════════╝");
        System.out.print("Opção: ");
    }

    // 1 - Cadastrar aluno com validação de entradas
    static void cadastrarAluno() {
        System.out.println("\n--- CADASTRAR ALUNO ---");

        System.out.print("Nome do aluno: ");
        sc.nextLine(); // limpa buffer
        String nome = sc.nextLine().trim();

        if (nome.isEmpty()) {
            System.out.println("Nome inválido! Cadastro cancelado.");
            return;
        }

        // Verifica nome duplicado
        for (Aluno a : alunos) {
            if (a.nome.equalsIgnoreCase(nome)) {
                System.out.println("Já existe um aluno com esse nome cadastrado.");
                return;
            }
        }

        double nota1 = lerNota("Nota 1 (0 a 10): ");
        double nota2 = lerNota("Nota 2 (0 a 10): ");

        Aluno novoAluno = new Aluno(proximaMatricula++, nome, nota1, nota2);
        alunos.add(novoAluno);

        System.out.println("\nAluno cadastrado com sucesso!");
        System.out.println(novoAluno);
    }

    // Lê e valida uma nota entre 0 e 10
    static double lerNota(String mensagem) {
        double nota = -1;
        while (nota < 0 || nota > 10) {
            System.out.print(mensagem);
            if (sc.hasNextDouble()) {
                nota = sc.nextDouble();
                if (nota < 0 || nota > 10) {
                    System.out.println("Nota inválida! Digite um valor entre 0 e 10.");
                }
            } else {
                System.out.println("Entrada inválida! Digite um número.");
                sc.next();
            }
        }
        return nota;
    }

    // 2 - Listar todos os alunos
    static void listarAlunos() {
        System.out.println("\n--- LISTA DE ALUNOS ---");

        if (alunos.isEmpty()) {
            System.out.println("Nenhum aluno cadastrado.");
            return;
        }

        System.out.println("Total: " + alunos.size() + " aluno(s)\n");
        for (Aluno a : alunos) {
            System.out.println(a);
        }
    }

    // 3 - Buscar por matrícula
    static void buscarPorMatricula() {
        System.out.println("\n--- BUSCAR POR MATRÍCULA ---");
        System.out.print("Digite a matrícula: ");

        if (!sc.hasNextInt()) {
            System.out.println("Matrícula inválida.");
            sc.next();
            return;
        }

        int matricula = sc.nextInt();
        boolean encontrado = false;

        for (Aluno a : alunos) {
            if (a.matricula == matricula) {
                System.out.println("\nAluno encontrado:");
                System.out.println(a);
                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            System.out.println("Aluno com matrícula " + matricula + " não encontrado.");
        }
    }

    // 4 - Buscar por nome
    static void buscarPorNome() {
        System.out.println("\n--- BUSCAR POR NOME ---");
        System.out.print("Digite o nome (ou parte dele): ");
        sc.nextLine(); // limpa buffer
        String busca = sc.nextLine().trim().toLowerCase();

        boolean encontrou = false;
        for (Aluno a : alunos) {
            if (a.nome.toLowerCase().contains(busca)) {
                if (!encontrou) System.out.println("\nResultados:");
                System.out.println(a);
                encontrou = true;
            }
        }

        if (!encontrou) {
            System.out.println("Nenhum aluno encontrado com esse nome.");
        }
    }

    // 5 - Remover aluno
    static void removerAluno() {
        System.out.println("\n--- REMOVER ALUNO ---");
        System.out.print("Digite a matrícula do aluno a remover: ");

        if (!sc.hasNextInt()) {
            System.out.println("Matrícula inválida.");
            sc.next();
            return;
        }

        int matricula = sc.nextInt();

        for (int i = 0; i < alunos.size(); i++) {
            if (alunos.get(i).matricula == matricula) {
                System.out.println("Aluno encontrado: " + alunos.get(i).nome);
                System.out.print("Confirmar remoção? (s/n): ");
                String confirmacao = sc.next();
                if (confirmacao.equalsIgnoreCase("s")) {
                    alunos.remove(i);
                    System.out.println("Aluno removido com sucesso.");
                } else {
                    System.out.println("Remoção cancelada.");
                }
                return;
            }
        }

        System.out.println("Aluno com matrícula " + matricula + " não encontrado.");
    }

    // 6 - Estatísticas da turma
    static void exibirEstatisticas() {
        System.out.println("\n--- ESTATÍSTICAS DA TURMA ---");

        if (alunos.isEmpty()) {
            System.out.println("Nenhum aluno cadastrado.");
            return;
        }

        int aprovados  = 0;
        int reprovados = 0;
        double somaMedias = 0;
        double maiorMedia = alunos.get(0).media;
        double menorMedia = alunos.get(0).media;
        String melhorAluno = alunos.get(0).nome;
        String piorAluno   = alunos.get(0).nome;

        for (Aluno a : alunos) {
            somaMedias += a.media;

            if (a.situacao.equals("Aprovado")) {
                aprovados++;
            } else {
                reprovados++;
            }

            if (a.media > maiorMedia) {
                maiorMedia  = a.media;
                melhorAluno = a.nome;
            }

            if (a.media < menorMedia) {
                menorMedia = a.media;
                piorAluno  = a.nome;
            }
        }

        double mediaGeral = somaMedias / alunos.size();

        System.out.println("Total de alunos   : " + alunos.size());
        System.out.printf( "Média geral       : %.2f%n", mediaGeral);
        System.out.println("Aprovados         : " + aprovados);
        System.out.println("Reprovados        : " + reprovados);
        System.out.printf( "Maior média       : %.1f (%s)%n", maiorMedia, melhorAluno);
        System.out.printf( "Menor média       : %.1f (%s)%n", menorMedia, piorAluno);
    }

    // -------------------------------------------------------
    // Main
    // -------------------------------------------------------
    public static void main(String[] args) {
        System.out.println("Bem-vindo ao Sistema de Cadastro de Alunos!");

        int opcao = -1;

        while (opcao != 0) {
            exibirMenu();

            if (!sc.hasNextInt()) {
                System.out.println("Opção inválida! Digite um número.");
                sc.next();
                continue;
            }

            opcao = sc.nextInt();

            switch (opcao) {
                case 1: cadastrarAluno();      break;
                case 2: listarAlunos();        break;
                case 3: buscarPorMatricula();  break;
                case 4: buscarPorNome();       break;
                case 5: removerAluno();        break;
                case 6: exibirEstatisticas();  break;
                case 0:
                    System.out.println("\nSistema encerrado. Até logo!");
                    break;
                default:
                    System.out.println("Opção inválida! Escolha entre 0 e 6.");
            }
        }

        sc.close();
    }
}
