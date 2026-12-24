package Q4;

import java.util.Random;

public class OneDiceGame extends DiceGame {
    public OneDiceGame(String player1, String player2, Random dice) {
        super(player1, player2, dice);
    }

    @Override
    protected void takeTurn(int p) {
        int first = roll();
        int turn = first;
        String detail = "rolls " + first;
        if (first == 6) {
            int second = roll();
            detail += " and " + second;
            if (second == 6) {
                turn = 0;
                detail += " (6 again: no score)";
            } else {
                turn = 6 + second;
            }
        }
        if (scores[p] + turn > 100) {
            detail += " (over 100: not counted)";
        } else {
            scores[p] += turn;
        }
        System.out.println(players[p] + " " + detail + " -> " + scores[p]);
    }

    @Override
    protected boolean hasWon(int p) {
        return scores[p] == 100;
    }
}
