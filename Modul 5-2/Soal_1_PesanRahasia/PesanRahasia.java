package Soal_1_PesanRahasia;

import java.util.Scanner;

public class PesanRahasia {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        StringBuilder pesan = new StringBuilder();
        int jumlahValid = 0;

        System.out.println("Masukkan 10 angka kode rahasia (1-7) satu per satu:");
        // Contoh uji: 5 3 4 4 6 2 6 7 4 1 -> HELLOWORLD

        while (jumlahValid < 10) {
            System.out.print("Angka ke-" + (jumlahValid + 1) + ": ");
            int kode = input.nextInt();
            char huruf = ' ';
            boolean valid = true;

            switch (kode) {
                case 1: huruf = 'D'; break;
                case 2: huruf = 'W'; break;
                case 3: huruf = 'E'; break;
                case 4: huruf = 'L'; break;
                case 5: huruf = 'H'; break;
                case 6: huruf = 'O'; break;
                case 7: huruf = 'R'; break;
                default:
                    System.out.println("Angka belum terpecahkan! Silakan masukkan angka baru (1-7).");
                    valid = false;
            }

            if (valid) {
                pesan.append(huruf);
                jumlahValid++;
            }
        }

        System.out.println("Pesan yang telah diuraikan: " + pesan.toString());
        input.close();
    }
}
