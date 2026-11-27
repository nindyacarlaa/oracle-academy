package Soal_4_Anagram;

import java.util.Arrays;
import java.util.Scanner;

public class CekAnagram {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan string pertama: ");
        String str1 = input.nextLine();

        System.out.print("Masukkan string kedua: ");
        String str2 = input.nextLine();

        // Hapus spasi dan tanda baca (hanya ambil huruf/angka) dan ubah ke huruf kecil
        String bersih1 = str1.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        String bersih2 = str2.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

        boolean isAnagram = false;

        if (bersih1.length() == bersih2.length()) {
            char[] arr1 = bersih1.toCharArray();
            char[] arr2 = bersih2.toCharArray();
            Arrays.sort(arr1);
            Arrays.sort(arr2);
            isAnagram = Arrays.equals(arr1, arr2);
        }

        if (isAnagram) {
            System.out.println("\"" + str1 + "\" ADALAH anagram dari \"" + str2 + "\".");
        } else {
            System.out.println("\"" + str1 + "\" BUKAN anagram dari \"" + str2 + "\".");
        }

        input.close();
    }
}
