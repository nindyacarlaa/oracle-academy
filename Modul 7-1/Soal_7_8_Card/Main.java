package Soal_7_8_Card;

import java.util.Scanner;

public class Main {
    public static Card drawRandomCard() {
        int suitNumber = (int) (Math.random() * 4.0 + 1);
        int faceNumber = (int) (Math.random() * 13.0 + 1);
        return new Card(suitNumber, faceNumber);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Soal 7 & 8a: Dua kartu acak pertama dan total poin
        Card card1 = drawRandomCard();
        Card card2 = drawRandomCard();

        int totalPoints = card1.points + card2.points;
        int cardCount = 2;

        System.out.println("Kartu 1: " + card1 + " (" + card1.points + " poin)");
        System.out.println("Kartu 2: " + card2 + " (" + card2.points + " poin)");
        System.out.println("Total nilai poin awal: " + totalPoints);

        // Soal 8b & 8c: Loop hingga poin > 21, pengguna berhenti, atau total kartu mencapai 5
        while (totalPoints <= 21 && cardCount < 5) {
            System.out.print("\nApakah Anda ingin kartu lagi? (y/n): ");
            char pilihan = input.next().toLowerCase().charAt(0);

            if (pilihan == 'y') {
                Card nextCard = drawRandomCard();
                cardCount++;
                totalPoints += nextCard.points;
                System.out.println("Kartu " + cardCount + ": " + nextCard + " (" + nextCard.points + " poin)");
                System.out.println("Total poin untuk semua " + cardCount + " kartu di Hand: " + totalPoints);
            } else {
                break;
            }
        }

        if (totalPoints > 21) {
            System.out.println("Total poin melebihi 21! Permainan berakhir.");
        } else if (cardCount == 5) {
            System.out.println("Anda sudah mencapai batas maksimal 5 kartu.");
        } else {
            System.out.println("Permainan selesai dengan total " + totalPoints + " poin.");
        }

        input.close();
    }
}
