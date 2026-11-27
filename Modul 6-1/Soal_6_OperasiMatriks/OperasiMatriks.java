package Soal_6_OperasiMatriks;

import java.util.Scanner;

public class OperasiMatriks {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.print("Masukkan ukuran matriks (2 untuk 2x2, 3 untuk 3x3): ");
        int n = input.nextInt();

        int[][] matriksA = new int[n][n];
        int[][] matriksB = new int[n][n];
        char pilihan;

        do {
            System.out.println("\n=== MENU OPERASI MATRIKS ===");
            System.out.println("a. Masukkan Matriks A");
            System.out.println("b. Masukkan Matriks B");
            System.out.println("c. Tampilkan A + B");
            System.out.println("d. Tampilkan A - B");
            System.out.println("e. Tampilkan A * B");
            System.out.println("f. Keluar");
            System.out.print("Pilih menu (a-f): ");
            pilihan = input.next().toLowerCase().charAt(0);

            switch (pilihan) {
                case 'a':
                    System.out.println("Input elemen Matriks A:");
                    isiMatriks(matriksA);
                    break;
                case 'b':
                    System.out.println("Input elemen Matriks B:");
                    isiMatriks(matriksB);
                    break;
                case 'c':
                    System.out.println("Hasil A + B:");
                    tampilkanMatriks(tambahMatriks(matriksA, matriksB));
                    break;
                case 'd':
                    System.out.println("Hasil A - B:");
                    tampilkanMatriks(kurangMatriks(matriksA, matriksB));
                    break;
                case 'e':
                    System.out.println("Hasil A * B:");
                    tampilkanMatriks(kaliMatriks(matriksA, matriksB));
                    break;
                case 'f':
                    System.out.println("Program selesai. Terima kasih!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        } while (pilihan != 'f');

        input.close();
    }

    public static void isiMatriks(int[][] m) {
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                System.out.print("Baris " + (i + 1) + ", Kolom " + (j + 1) + ": ");
                m[i][j] = input.nextInt();
            }
        }
    }

    public static int[][] tambahMatriks(int[][] a, int[][] b) {
        int n = a.length;
        int[][] hasil = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                hasil[i][j] = a[i][j] + b[i][j];
            }
        }
        return hasil;
    }

    public static int[][] kurangMatriks(int[][] a, int[][] b) {
        int n = a.length;
        int[][] hasil = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                hasil[i][j] = a[i][j] - b[i][j];
            }
        }
        return hasil;
    }

    public static int[][] kaliMatriks(int[][] a, int[][] b) {
        int n = a.length;
        int[][] hasil = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                for (int k = 0; k < n; k++) {
                    hasil[i][j] += a[i][k] * b[k][j];
                }
            }
        }
        return hasil;
    }

    public static void tampilkanMatriks(int[][] m) {
        for (int[] baris : m) {
            for (int val : baris) {
                System.out.print(val + "\t");
            }
            System.out.println();
        }
    }
}
