import java.util.Scanner;
public class coba2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] peserta = new int[3];
        int[] juri = new int[3];
        int total;
        int rata;
        

        for (int i = 1; i <= peserta.length; i++) {
            System.out.println("Peserta " + i);
            rata = 0;
            for (int j = 0; j < juri.length; j++) {
                System.out.println("masukkan nilai juri " + (j + 1) + " untuk peserta " + i + ": ");
                juri[j] = input.nextInt();
                rata = rata + juri[j];
            }
            rata = rata / juri.length;
            System.out.println("Rata rata: " + rata);

            System.out.println();
        }
        
    }
}