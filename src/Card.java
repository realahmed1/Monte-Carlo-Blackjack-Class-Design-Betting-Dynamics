/*
 * Name: Ismaila Ahmed
 * File: Card.java
 * Purpose: Represents a playing card used in simplified Blackjack.
 *          Each card stores only its numeric value (2–11) for this project.
 */

public class Card {

    /**
     * The value of the card.
     * Valid values for this project: 2–11 (where 11 represents Ace).
     */
    private int value;

    /**
     * Constructs a card with the specified value.
     * @param val the card value (2–11)
     * @throws IllegalArgumentException if val is out of range
     */
    public Card(int val) {
        if (val < 2 || val > 11) {
            throw new IllegalArgumentException("Card value must be in [2, 11], got: " + val);
        }
        this.value = val;
    }

    /**
     * Returns the value of the card.
     * @return the value of the card
     */
    public int getValue() {
        return this.value;
    }
    
    /**
     * Returns a string representation of this card.
     * For the tests, this must be just the numeric value as a string.
     */
    public String toString() {
        return Integer.toString(this.value);
    }
}

