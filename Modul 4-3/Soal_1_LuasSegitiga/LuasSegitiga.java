package Soal_1_LuasSegitiga;

import java.util.Scanner;

public class LuasSegitiga {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan alas segitiga (b): ");
        double b = input.nextDouble();

        System.out.print("Masukkan tinggi segitiga (h): ");
        double h = input.nextDouble();

        double luas = (1.0 / 2.0) * b * h;

        System.out.println("Luas segitiga adalah: " + luas);
        input.close();
    }
}
