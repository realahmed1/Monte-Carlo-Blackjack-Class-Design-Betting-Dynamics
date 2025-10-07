/*
 * Name: Ismaila Ahmed
 * File: Hand.java
 * Purpose: Implements a hand of playing cards for Blackjack.
 */



import java.util.ArrayList;
public class Hand {

    /** List of cards in the hand. 
     *  If you must use your own list from lab, replace ArrayList<Card> with your class
     *  (e.g., MyArrayList<Card>) and ensure it has add(), get(), size(), clear().
     */
    private ArrayList<Card> cards;

    /**
     * Creates an empty hand as an ArrayList of Cards.
     */
    public Hand() {
        this.cards = new ArrayList<>();
    }

    /**
     * Removes any cards currently in the hand.
     */
    public void reset() {
        this.cards.clear();
    }

    /**
     * Adds the specified card to the hand.
     * @param card the card to be added to the hand
     */
    public void add(Card card) {
        this.cards.add(card);
    }

    /**
     * Returns the number of cards in the hand.
     * @return the number of cards in the hand
     */
    public int size() {
        return this.cards.size();
    }

    /**
     * Returns the card in the hand specified by the given index.
     * @param index the index of the card in the hand.
     * @return the card in the hand at the specified index.
     */
    public Card getCard(int index) {
        return this.cards.get(index);
    }

    /**
     * Returns the summed value over all cards in the hand.
     * @return the summed value over all cards in the hand
     */
    public int getTotalValue() {
        int sum = 0;
        for (int i = 0; i < this.cards.size(); i++) {
            sum += this.cards.get(i).getValue();
        }
        return sum;
    }

    /**
     * Returns a string representation of the hand.
     * Expected format: "[2, 3, 4] : 9"
     * @return a string representation of the hand
     */
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < this.cards.size(); i++) {
            sb.append(this.cards.get(i).toString());
            if (i < this.cards.size() - 1) sb.append(", ");
        }
        sb.append("] : ").append(getTotalValue());
        return sb.toString();
    }
}
