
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
     * Player hits until total >= 16. Return false if player busts (> 21), true otherwise.
     */
    public boolean playerTurn() {
        while (player.getTotalValue() < 16) {
            player.add(deck.deal());
        }
        return player.getTotalValue() <= 21;
    }

    /**
     * Dealer hits until total >= 17. Return false if dealer busts (> 21), true otherwise.
     */
    public boolean dealerTurn() {
        while (dealer.getTotalValue() < 17) {
            dealer.add(deck.deal());
        }
        return dealer.getTotalValue() <= 21;
    }

    /**
     * Play a single game. Return -1 dealer win, 0 push, 1 player win.
     * If verbose, print initial (after deal) and final hands plus outcome.
     */
    public int game(boolean verbose) {
        reset();
        deal();

        if (verbose) {
            System.out.println("Initial:");
            System.out.println("Player " + player);
            System.out.println("Dealer " + dealer);
        }

        // Player plays
        boolean playerOk = playerTurn();
        if (!playerOk) {
            if (verbose) {
                System.out.println("Final:");
                System.out.println("Player " + player + " (bust)");
                System.out.println("Dealer " + dealer);
                System.out.println("Result: dealer");
            }
            return -1; // dealer wins if player busts
        }

        // Dealer plays
        boolean dealerOk = dealerTurn();

        int p = player.getTotalValue();
        int d = dealer.getTotalValue();

        int result;
        if (!dealerOk) {
            result = 1; // dealer busts → player wins
        } else if (p > d) {
            result = 1;
        } else if (p < d) {
            result = -1;
        } else {
            result = 0; // push
        }

        if (verbose) {
            System.out.println("Final:");
            System.out.println("Player " + player + (playerOk && p > 21 ? " (bust)" : ""));
            System.out.println("Dealer " + dealer + (dealerOk && d > 21 ? " (bust)" : ""));
            System.out.println("Result: " + (result == 1 ? "player" : result == -1 ? "dealer" : "push"));
        }

        return result;
    }

    /** Simple manual run: play one verbose game. */
    public static void main(String[] args) {
        Blackjack bj = new Blackjack();
        bj.game(true);
    }

    /** Helpful for debugging/printing game state at any time. */
    public String toString() {
        return "Player " + player + " | Dealer " + dealer;
    }
}
