public class Secao10_Break_Q2 {
    public static void main(String[] args) {
        System.out.println("Números de 1 a 10 (ignorando o 7):");
        for (int i = 1; i <= 10; i++) {
            if (i == 7) {
                continue;
            }
            System.out.print(i + " ");
        }
        System.out.println();
    }
}
