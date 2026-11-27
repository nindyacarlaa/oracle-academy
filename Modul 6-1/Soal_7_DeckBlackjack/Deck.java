package Soal_7_DeckBlackjack;

import java.util.Random;

public class Deck {
    Card[] cardArray = new Card[52];
    int nextCardIndex = 0;

    Deck() {
        int suits = 4;
        int cardType = 13;
        int cardCount = 0;

        for (int i = 1; i <= suits; i++) {
            for (int j = 1; j <= cardType; j++) {
                cardArray[cardCount] = new Card(i, j);
                cardCount++;
            }
        }
    }

    public void print() {
        for (int i = 0; i < cardArray.length; i++) {
            System.out.println(cardArray[i]);
        }
    }

    // Soal 7a: Method shuffle untuk mengacak deck
    public void shuffle() {
        Random rand = new Random();
        for (int i = cardArray.length - 1; i > 0; i--) {
            int j = rand.nextInt(i + 1);
            Card temp = cardArray[i];
            cardArray[i] = cardArray[j];
            cardArray[j] = temp;
        }
        nextCardIndex = 0;
    }

    public Card deal() {
        if (nextCardIndex < cardArray.length) {
            return cardArray[nextCardIndex++];
        }
        return null;
    }
}
