/*
file name:      BlackjackTests.java
Authors:        Ismaila Ahmed.
last modified:  24/09/2025.

How to run:     java -ea BlackjackTests
Expected ballpark (±1%):
                Draw percent:   8%
                Dealer percent: 49%
                Player percent: 41%     
                
*/

public class BlackjackTests {

    public static void blackjackTests() {
        final int GAMES = 10_000;

        Blackjack bj = new Blackjack(); // reuse this one object
        int dealerWins = 0;
        int playerWins = 0;
        int pushes     = 0;

        for (int i = 0; i < GAMES; i++) {
            int r = bj.game(false); // silent game
            if (r == -1) dealerWins++;
            else if (r == 0) pushes++;
            else playerWins++;
        }

        double drawPct   = pushes     * 100.0 / GAMES;
        double dealerPct = dealerWins * 100.0 / GAMES;
        double playerPct = playerWins * 100.0 / GAMES;

        System.out.printf("Games: %,d%n", GAMES);
        System.out.printf("Draw percent:   %.2f%%%n", drawPct);
        System.out.printf("Dealer percent: %.2f%%%n", dealerPct);
        System.out.printf("Player percent: %.2f%%%n", playerPct);

        // Loose sanity checks (±1.5%) to avoid rare random failures
        assert Math.abs(drawPct   - 8.0)  <= 1.5 : "Draw percent out of range";
        assert Math.abs(dealerPct - 49.0) <= 1.5 : "Dealer percent out of range";
        assert Math.abs(playerPct - 41.0) <= 1.5 : "Player percent out of range";

        System.out.println("*** Done testing Blackjack! ***");
    }

    public static void main(String[] args) {
        blackjackTests();
    }
}
