public class Secao10_Break_Q1 {
    public static void main(String[] args) {
        System.out.println("Números de 1 a 10 (para no 5):");
        for (int i = 1; i <= 10; i++) {
            if (i == 5) {
                System.out.println("Encontrei o 5! Parando.");
                break;
            }
            System.out.print(i + " ");
        }
        System.out.println();
    }
}
