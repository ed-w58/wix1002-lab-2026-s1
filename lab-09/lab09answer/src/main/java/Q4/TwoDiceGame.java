package Q4;

import java.util.Random;

public class TwoDiceGame extends DiceGame {
    public TwoDiceGame(String player1, String player2, Random dice) {
        super(player1, player2, dice);
    }

    @Override
    protected void takeTurn(int p) {
        boolean again = true;
        while (again) {
            int d1 = roll();
            int d2 = roll();
            scores[p] += d1 + d2;
            again = d1 == d2 && !hasWon(p);
            System.out.println(players[p] + " rolls " + d1 + " and " + d2 + " -> " + scores[p]
                    + (again ? "  (double: roll again)" : ""));
        }
    }
}
