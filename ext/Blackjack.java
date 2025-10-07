/*
 * Name: Ismaila Ahmed
 * File: Blackjack.java
 * Purpose: Implements a simplified Blackjack game for Monte-Carlo simulation.
 */

public class Blackjack {

    private Deck deck;
    private Hand player;
    private Hand dealer;

    /** Set up a game (fresh deck, shuffled, empty hands). */
    public Blackjack() {
        this.deck = new Deck();
        this.deck.shuffle();
        this.player = new Hand();
        this.dealer = new Hand();
    }

    /**
     * Reset state for a new game.
     * Rebuild + shuffle only if deck has fewer than 26 cards left.
     * Always clear both hands.
     */
    public void reset() {
        if (deck.size() < 26) {
            deck.build();
            deck.shuffle();
        }
        player.reset();
        dealer.reset();
    }

    /** Deal two cards each: player, dealer, player, dealer (top of deck each time). */
    public void deal() {
        player.add(deck.deal());
        dealer.add(deck.deal());
        player.add(deck.deal());
        dealer.add(deck.deal());
    }

    /**
     * Player hits until best (flex-Ace) total >= 16.
     * @return false if player busts (>21 by best value), true otherwise.
     */
    public boolean playerTurn() {
        while (player.getBestValue() < 16) {
            player.add(deck.deal());
        }
        return player.getBestValue() <= 21;
    }

    /**
     * Dealer hits until best (flex-Ace) total >= 17.
     * We choose to STAND on all 17 (including soft 17).
     * @return false if dealer busts (>21 by best value), true otherwise.
     */
    public boolean dealerTurn() {
        while (dealer.getBestValue() < 17) {
            dealer.add(deck.deal());
        }
        return dealer.getBestValue() <= 21;
    }

    /**
     * Play a single game. Return -1 dealer win, 0 push, 1 player win.
     * If verbose, print initial and final hands plus outcome.
     * Natural Blackjack (two cards = 21) beats any other 21; BJ vs BJ is a push.
     */
    public int game(boolean verbose) {
        reset();
        deal();

        if (verbose) {
            System.out.println("Initial:");
            System.out.println("Player " + player + (player.isBlackjack() ? " (BLACKJACK)" : ""));
            System.out.println("Dealer " + dealer + (dealer.isBlackjack() ? " (BLACKJACK)" : ""));
        }

        // Natural-blackjack checks first
        boolean pBJ = player.isBlackjack();
        boolean dBJ = dealer.isBlackjack();
        if (pBJ || dBJ) {
            int result = (pBJ && dBJ) ? 0 : (pBJ ? 1 : -1);
            if (verbose) {
                System.out.println("Final:");
                System.out.println("Player " + player + (pBJ ? " (BLACKJACK)" : ""));
                System.out.println("Dealer " + dealer + (dBJ ? " (BLACKJACK)" : ""));
                System.out.println("Result: " + (result == 1 ? "player" : result == -1 ? "dealer" : "push"));
            }
            return result;
        }

        // Otherwise play out the hand using flexible Ace values
        boolean playerOk = playerTurn();
        if (!playerOk) {
            if (verbose) {
                System.out.println("Final:");
                System.out.println("Player " + player + " (bust, " + player.getBestValue() + ")");
                System.out.println("Dealer " + dealer + " (" + dealer.getBestValue() + ")");
                System.out.println("Result: dealer");
            }
            return -1;
        }

        boolean dealerOk = dealerTurn();

        int p = player.getBestValue();
        int d = dealer.getBestValue();

        int result;
        if (!dealerOk) {
            result = 1; // dealer busts
        } else if (p > d) {
            result = 1;
        } else if (p < d) {
            result = -1;
        } else {
            result = 0; // push
        }

        if (verbose) {
            System.out.println("Final:");
            System.out.println("Player " + player + " (" + p + ")");
            System.out.println("Dealer " + dealer + " (" + d + ")");
            System.out.println("Result: " + (result == 1 ? "player" : result == -1 ? "dealer" : "push"));
        }

        return result;
    }

    /** Simple manual run: play one verbose game. */
    public static void main(String[] args) {
        Blackjack bj = new Blackjack();
        bj.game(true);
    }

    public String toString() {
        return "Player " + player + " | Dealer " + dealer;
    }
}
