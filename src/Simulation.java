/*
 * Name: Ismaila Ahmed
 * File: Simulation.java
 * Purpose: Runs multiple batches of Blackjack games and reports results.
 */


public class Simulation {

    private static class Totals {
        int dealerWins, playerWins, pushes, games;
        Totals(int g) { games = g; }
        void add(int r) {
            if (r == -1) dealerWins++;
            else if (r == 0) pushes++;
            else playerWins++;
        }
        void print(String label) {
            double dPct = dealerWins * 100.0 / games;
            double pPct = playerWins * 100.0 / games;
            double tPct = pushes     * 100.0 / games;
            System.out.printf("%s%n", label);
            System.out.printf("  Games: %,d%n", games);
            System.out.printf("  Dealer:  %,d (%.2f%%)%n", dealerWins, dPct);
            System.out.printf("  Player:  %,d (%.2f%%)%n", playerWins, pPct);
            System.out.printf("  Draws:   %,d (%.2f%%)%n", pushes,     tPct);
            System.out.println();
        }
    }

    private static Totals runBatch(int games) {
        Blackjack bj = new Blackjack();
        Totals t = new Totals(games);
        for (int i = 0; i < games; i++) t.add(bj.game(false));
        return t;
    }

    public static void main(String[] args) {
        boolean full = args.length > 0 && args[0].equalsIgnoreCase("--full");

        if (full) {
            System.out.println("=== Blackjack Monte-Carlo Simulation (full) ===\n");
            runBatch(100).print("Batch A: 100 games");
            runBatch(1_000).print("Batch B: 1,000 games");
            runBatch(10_000).print("Batch C: 10,000 games");
        } else {
            System.out.println("=== Blackjack Monte-Carlo Simulation (1000 games) ===\n");
            runBatch(1_000).print("Batch: 1,000 games");
        }
        System.out.println("Done.");
    }
}
