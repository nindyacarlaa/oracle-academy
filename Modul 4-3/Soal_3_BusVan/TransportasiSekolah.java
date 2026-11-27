package Soal_3_BusVan;

import java.util.Scanner;

public class TransportasiSekolah {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        final int KAPASITAS_BUS = 45;

        System.out.print("Masukkan jumlah orang yang mendaftar perjalanan sekolah: ");
        int jumlahPendaftar = input.nextInt();

        int jumlahBus = jumlahPendaftar / KAPASITAS_BUS;
        int penumpangVan = jumlahPendaftar % KAPASITAS_BUS;

        System.out.println("Jumlah bus yang diperlukan (terisi penuh): " + jumlahBus + " bus");
        System.out.println("Total jumlah orang yang harus naik van: " + penumpangVan + " orang");
        input.close();
    }
}
