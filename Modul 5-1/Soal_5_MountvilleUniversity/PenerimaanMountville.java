package Soal_5_MountvilleUniversity;

import java.util.Scanner;

public class PenerimaanMountville {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Apakah Anda valedictorian atau salutatorian? (true/false): ");
        boolean isTopRank = input.nextBoolean();

        System.out.print("Masukkan jumlah siswa di sekolah Anda: ");
        int jumlahSiswa = input.nextInt();

        System.out.print("Masukkan GPA Anda: ");
        double gpa = input.nextDouble();

        System.out.print("Masukkan skor SAT Anda: ");
        int sat = input.nextInt();

        boolean diterima = false;

        if ((isTopRank && jumlahSiswa >= 1400) ||
            (gpa >= 4.0 && sat >= 1100) ||
            (gpa >= 3.5 && sat >= 1300) ||
            (gpa >= 3.0 && sat >= 1500)) {
            diterima = true;
        }

        if (diterima) {
            System.out.println("Selamat! Anda DITERIMA di Mountville University.");
        } else {
            System.out.println("Maaf, Anda belum memenuhi kriteria penerimaan Mountville University.");
        }
        input.close();
    }
}
