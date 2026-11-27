package Soal_7_DeckBlackjack;

public class Hand {
    Card[] cards = new Card[5];
    int cardCount = 0;

    public void addCard(Card c) {
        if (cardCount < 5 && c != null) {
            cards[cardCount] = c;
            cardCount++;
        }
    }

    // Soal 7c: Hitung poin & otomatis turunkan Ace dari 11 ke 1 jika total > 21
    public int getTotalPoints() {
        int total = 0;
        int aceCount = 0;

        for (int i = 0; i < cardCount; i++) {
            total += cards[i].points;
            if (cards[i].name.equals("Ace")) {
                aceCount++;
            }
        }

        while (total > 21 && aceCount > 0) {
            total -= 10; // Ubah nilai Ace dari 11 menjadi 1
            aceCount--;
        }

        return total;
    }

    public void displayHand(String owner) {
        System.out.println("--- Kartu " + owner + " ---");
        for (int i = 0; i < cardCount; i++) {
            System.out.println((i + 1) + ". " + cards[i]);
        }
        System.out.println("Total Poin " + owner + ": " + getTotalPoints());
    }
}
