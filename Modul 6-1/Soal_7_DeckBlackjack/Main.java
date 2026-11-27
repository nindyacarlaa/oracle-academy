package Soal_7_DeckBlackjack;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Deck d = new Deck();

        // Soal 7a: Shuffle dan verifikasi
        d.shuffle();
        System.out.println("=== Deck Berhasil Diacak ===");

        // Soal 7b, 7c, 7d: Permainan Pemain vs Dealer
        Hand playerHand = new Hand();
        Hand dealerHand = new Hand();

        playerHand.addCard(d.deal());
        playerHand.addCard(d.deal());

        dealerHand.addCard(d.deal());
        dealerHand.addCard(d.deal());

        playerHand.displayHand("Pemain");

        while (playerHand.cardCount < 5 && playerHand.getTotalPoints() <= 21) {
            System.out.print("\nApakah Anda ingin mengambil kartu lagi? (y/n): ");
            char jawab = input.next().toLowerCase().charAt(0);
            if (jawab == 'y') {
                playerHand.addCard(d.deal());
                playerHand.displayHand("Pemain");
            } else {
                break;
            }
        }

        int playerPoints = playerHand.getTotalPoints();
        if (playerPoints > 21) {
            System.out.println("\nTotal poin Anda melebihi 21 (Bust)! Dealer menang.");
            input.close();
            return;
        }

        // Giliran Dealer: berhenti jika >= 16 atau kartu mencapai 5
        while (dealerHand.getTotalPoints() < 16 && dealerHand.cardCount < 5) {
            dealerHand.addCard(d.deal());
        }

        System.out.println();
        dealerHand.displayHand("Dealer");
        int dealerPoints = dealerHand.getTotalPoints();

        System.out.println("\n=== HASIL AKHIR ===");
        if (dealerPoints > 21 || playerPoints > dealerPoints) {
            System.out.println("Selamat! Anda mengalahkan Dealer!");
        } else if (playerPoints < dealerPoints) {
            System.out.println("Dealer menang!");
        } else {
            System.out.println("Hasil Seri (Tie)!");
        }

        input.close();
    }
}
