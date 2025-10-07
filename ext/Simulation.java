/*
 * Name: Ismaila Ahmed
 * File: Simulation.java
 * Purpose: Runs multiple batches of Blackjack games and reports results.
 */


public class Simulation {

    private static class Totals {
        int dealerWins, playerWins, pushes, games;
        Totals(int g) { games = g; }
        void add(int result) {
            if (result == -1) dealerWins++;
            else if (result == 0) pushes++;
            else playerWins++;
        }
        void print(String label) {
            double drawPct   = pushes     * 100.0 / games;
            double dealerPct = dealerWins * 100.0 / games;
            double playerPct = playerWins * 100.0 / games;

            System.out.printf("%s%n", label);
            System.out.printf("  Games: %,d%n", games);
            System.out.printf("  Draws:   %,d (%.2f%%)%n", pushes,     drawPct);
            System.out.printf("  Dealer:  %,d (%.2f%%)%n", dealerWins, dealerPct);
            System.out.printf("  Player:  %,d (%.2f%%)%n", playerWins, playerPct);
            System.out.println();
        }
    }

    /** Run one batch using a single Blackjack object, as required. */
    private static Totals runBatch(int games) {
        Blackjack bj = new Blackjack(); // reuse within this batch
        Totals t = new Totals(games);
        for (int i = 0; i < games; i++) {
            t.add(bj.game(false));
        }
        return t;
    }

    /** Runs 100, 1,000, and 10,000 simulations and prints nicely formatted results. */
    public static void main(String[] args) {
        Totals t100   = runBatch(100);
        Totals t1000  = runBatch(1_000);
        Totals t10000 = runBatch(10_000);

        System.out.println("=== Blackjack Monte-Carlo Simulation ===\n");
        t100.print("Batch A: 100 games");
        t1000.print("Batch B: 1,000 games");
        t10000.print("Batch C: 10,000 games");
        System.out.println("Done.");
    }
}
