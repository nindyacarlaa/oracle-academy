package Soal_7_KebutuhanCat;

import java.util.Scanner;

public class HitungCatRuangan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan panjang ruangan (kaki): ");
        double panjang = input.nextDouble();

        System.out.print("Masukkan lebar ruangan (kaki): ");
        double lebar = input.nextDouble();

        System.out.print("Masukkan tinggi ruangan (kaki): ");
        double tinggi = input.nextDouble();

        double luasDinding = 2 * (panjang * tinggi) + 2 * (lebar * tinggi);
        double luasLangit = panjang * lebar;
        double totalLuas = luasDinding + luasLangit;

       
        int totalLiterDibutuhkan = (int) Math.ceil(totalLuas / 300.0);

        int ember5Liter = totalLiterDibutuhkan / 5;
        int sisaLiter = totalLiterDibutuhkan % 5;
        int ember1Liter = sisaLiter;

       
        if (ember1Liter >= 4) {
            ember5Liter += 1;
            ember1Liter = 0;
        }

        int totalHarga = (ember5Liter * 15) + (ember1Liter * 4);

        System.out.println("\nTotal luas area yang dicat: " + totalLuas + " kaki persegi");
        System.out.println("Kombinasi kaleng cat optimal:");
        System.out.println("- Ember 5 liter ($15): " + ember5Liter + " kaleng");
        System.out.println("- Ember 1 liter ($4) : " + ember1Liter + " kaleng");
        System.out.println("Total biaya cat: $" + totalHarga);

        input.close();
    }
}
