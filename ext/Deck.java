/*
 * Name: Ismaila Ahmed
 * File: Deck.java
 * Purpose: Implements a standard deck of playing cards with shuffle and deal functionality.
 */



import java.util.ArrayList;
import java.util.Random;

public class Deck {

    /** Cards in the deck, index 0 is the “top”. */
    private ArrayList<Card> cards;

    /** RNG for shuffling. */
    private final Random rng = new Random();

    /**
     * Creates the underlying deck as an ArrayList of Card objects.
     * Calls build() to build a fresh 52-card deck.
     */
    public Deck() {
        this.cards = new ArrayList<>();
        build();
    }

    /**
     * Builds the underlying deck as a standard 52 card deck (by value only for this project):
     * - 4 each of values 2–9  (32 cards)
     * - 16 cards of value 10  (10, J, Q, K)
     * - 4 cards of value 11   (Ace)
     * Replaces any current deck stored.
     */
    public void build() {
        this.cards.clear();

        // 4 of each 2..9
        for (int v = 2; v <= 9; v++) {
            for (int k = 0; k < 4; k++) {
                this.cards.add(new Card(v));
            }
        }

        // 16 tens (10, J, Q, K)
        for (int k = 0; k < 16; k++) {
            this.cards.add(new Card(10));
        }

        // 4 aces (value 11 in the simplified rules)
        for (int k = 0; k < 4; k++) {
            this.cards.add(new Card(11));
        }
    }

    /**
     * Returns the number of cards left in the deck.
     * @return the number of cards left in the deck
     */
    public int size() {
        return this.cards.size();
    }

    /**
     * Returns and removes the first (top) card of the deck.
     * @return the first card of the deck
     * @throws IllegalStateException if the deck is empty
     */
    public Card deal() {
        if (this.cards.isEmpty()) {
            throw new IllegalStateException("Cannot deal from an empty deck.");
        }
        return this.cards.remove(0);
    }

    /**
     * Shuffles the cards currently in the deck using Fisher–Yates (uniform) shuffle.
     */
    public void shuffle() {
        for (int i = this.cards.size() - 1; i > 0; i--) {
            int j = rng.nextInt(i + 1); // 0..i
            // swap cards[i] and cards[j]
            Card tmp = this.cards.get(i);
            this.cards.set(i, this.cards.get(j));
            this.cards.set(j, tmp);
        }
    }

    /**
     * Returns a string representation of the deck (values in order).
     * Example: "[2, 2, 2, 2, 3, 3, ...]".
     */
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < this.cards.size(); i++) {
            sb.append(this.cards.get(i).toString());
            if (i < this.cards.size() - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }
}
