/*
 * Name: Ismaila Ahmed
 * File: BettingSimulation.java
 * Purpose: Runs multiple batches of Blackjack games and reports results.
 *        Compares three betting strategies: Flat, Martingale, Paroli.
 *      Assumes even-money payouts (no Blackjacks).
 *      Note: This is a simple simulation for educational purposes.
 *     Real gambling involves more complexity and risk. Use responsibly.
 *     See https://en.wikipedia.org/wiki/Betting_system
 */


public class BettingSimulation {

    enum StrategyType { FLAT, MARTINGALE, PAROLI }

    static class SessionResult {
        final StrategyType strategy;
        final int games;
        final int baseBet;
        final int tableLimit;
        int bankrollStart;
        int bankrollEnd;
        int handsWon, handsLost, handsPush;
        int maxBetPlaced;
        int maxDrawdown; // largest drop from a peak bankroll
        boolean busted;  // bankroll hit 0

        SessionResult(StrategyType s, int games, int baseBet, int tableLimit, int bankrollStart) {
            this.strategy = s;
            this.games = games;
            this.baseBet = baseBet;
            this.tableLimit = tableLimit;
            this.bankrollStart = bankrollStart;
            this.bankrollEnd = bankrollStart;
        }

        void tallyWin()  { handsWon++; }
        void tallyLoss() { handsLost++; }
        void tallyPush() { handsPush++; }
    }

    /** Run a single session with the given strategy. */
    static SessionResult runSession(StrategyType strategy,
                                    int games,
                                    int baseBet,
                                    int tableLimit,
                                    int startingBankroll) {

        Blackjack bj = new Blackjack(); // reuse within the session
        SessionResult res = new SessionResult(strategy, games, baseBet, tableLimit, startingBankroll);

        int bankroll = startingBankroll;
        int peak = bankroll;       // for max drawdown
        int drawdown = 0;

        int currentBet = baseBet;
        int paroliStep = 0;        // for Paroli ladder (e.g., 0..2 then reset)
        final int PAROLI_MAX_STEPS = 3; // 1x, 2x, 4x then reset

        for (int i = 0; i < games; i++) {
            if (bankroll <= 0) { // cannot continue
                res.busted = true;
                break;
            }

            // Choose bet for this hand based on strategy + constraints
            currentBet = computeBet(strategy, baseBet, tableLimit, bankroll, currentBet, paroliStep, PAROLI_MAX_STEPS);

            // record max bet
            if (currentBet > res.maxBetPlaced) res.maxBetPlaced = currentBet;

            // Place result: -1 dealer win, 0 push, 1 player win
            int outcome = bj.game(false);

            if (outcome == 1) {
                bankroll += currentBet;
                res.tallyWin();

                if (strategy == StrategyType.MARTINGALE) {
                    currentBet = baseBet; // reset after win
                } else if (strategy == StrategyType.PAROLI) {
                    // advance ladder on win, but cap steps
                    paroliStep = Math.min(paroliStep + 1, PAROLI_MAX_STEPS);
                }
            } else if (outcome == -1) {
                bankroll -= currentBet;
                res.tallyLoss();

                if (strategy == StrategyType.MARTINGALE) {
                    // doubling will be applied next computeBet call
                } else if (strategy == StrategyType.PAROLI) {
                    paroliStep = 0; // reset ladder
                }
            } else { // push
                res.tallyPush();
                if (strategy == StrategyType.MARTINGALE) {
                    currentBet = baseBet; // treat push as reset to keep risk modest
                } else if (strategy == StrategyType.PAROLI) {
                    // keep paroli ladder where it is or reset? We'll reset for simplicity
                    paroliStep = 0;
                }
            }

            // Track drawdown from peaks
            if (bankroll > peak) {
                peak = bankroll;
            } else {
                drawdown = Math.max(drawdown, peak - bankroll);
            }

            if (bankroll <= 0) {
                res.busted = true;
                break;
            }
        }

        res.bankrollEnd = bankroll;
        res.maxDrawdown = drawdown;
        return res;
    }

    /**
     * Compute bet based on strategy and constraints.
     * Ensures: bet >= baseBet (except when bankroll smaller), bet <= tableLimit, bet <= bankroll.
     */
    static int computeBet(StrategyType strategy,
                          int baseBet,
                          int tableLimit,
                          int bankroll,
                          int prevBet,
                          int paroliStep,
                          int PAROLI_MAX_STEPS) {

        int bet = baseBet;

        switch (strategy) {
            case FLAT:
                bet = baseBet;
                break;

            case MARTINGALE:
                // After a loss, caller keeps prevBet as-is; double now.
                // If last outcome was a loss, prevBet would already be the larger number;
                // but we don't know outcome here. We approximate by:
                // - If prevBet > baseBet, continue doubling, else start at base.
                bet = (prevBet > baseBet) ? prevBet * 2 : baseBet;
                break;

            case PAROLI:
                // Positive progression on wins: 1x, 2x, 4x, then reset to base
                // paroliStep counts completed wins in the current streak
                // step 0 -> 1x, step 1 -> 2x, step 2+ -> 4x
                if (paroliStep <= 0) bet = baseBet;
                else if (paroliStep == 1) bet = baseBet * 2;
                else bet = baseBet * 4; // cap at 4x
                break;
        }

        // Apply constraints
        bet = Math.max(1, bet);           // at least 1
        bet = Math.max(bet, baseBet);     // ensure base
        bet = Math.min(bet, tableLimit);  // respect table limit
        bet = Math.min(bet, bankroll);    // cannot bet more than bankroll

        return bet;
    }

    /** Pretty-print one result block. */
    static void print(SessionResult r) {
        int totalHands = r.handsWon + r.handsLost + r.handsPush;
        double winPct = totalHands == 0 ? 0 : (r.handsWon * 100.0 / totalHands);
        double lossPct = totalHands == 0 ? 0 : (r.handsLost * 100.0 / totalHands);
        double pushPct = totalHands == 0 ? 0 : (r.handsPush * 100.0 / totalHands);
        int net = r.bankrollEnd - r.bankrollStart;

        System.out.println("=== Strategy: " + r.strategy + " ===");
        System.out.printf("Hands: %,d | W: %,d (%.2f%%)  L: %,d (%.2f%%)  P: %,d (%.2f%%)%n",
                totalHands, r.handsWon, winPct, r.handsLost, lossPct, r.handsPush, pushPct);
        System.out.printf("Bankroll: start %,d  ->  end %,d  (net %+d)%n", r.bankrollStart, r.bankrollEnd, net);
        System.out.printf("Max Bet Placed: %,d | Max Drawdown: %,d | Busted: %s%n", r.maxBetPlaced, r.maxDrawdown, r.busted);
        System.out.println();
    }

    /**
     * Run a quick comparison of three strategies over the same session length.
     * Adjust constants below to explore risk/return.
     */
    public static void main(String[] args) {
        final int GAMES_PER_SESSION = 1000;   // hands per strategy
        final int STARTING_BANKROLL = 1000;   // total chips
        final int BASE_BET = 10;              // base unit
        final int TABLE_LIMIT = 640;          // realistic cap (prevents runaway Martingale)

        SessionResult flat       = runSession(StrategyType.FLAT, GAMES_PER_SESSION, BASE_BET, TABLE_LIMIT, STARTING_BANKROLL);
        SessionResult martingale = runSession(StrategyType.MARTINGALE, GAMES_PER_SESSION, BASE_BET, TABLE_LIMIT, STARTING_BANKROLL);
        SessionResult paroli     = runSession(StrategyType.PAROLI, GAMES_PER_SESSION, BASE_BET, TABLE_LIMIT, STARTING_BANKROLL);

        System.out.println("=== Blackjack Betting Strategy Simulation (even-money payouts) ===\n");
        print(flat);
        print(martingale);
        print(paroli);

        System.out.println("Notes:");
        System.out.println("- These outcomes are stochastic; run multiple times to see variability.");
        System.out.println("- Martingale can show profit with fewer wins, but risks rare large losses near the table limit.");
        System.out.println("- Paroli limits downside (bets grow only on streaks) and can end up ahead on clusters of wins.");
    }
}
