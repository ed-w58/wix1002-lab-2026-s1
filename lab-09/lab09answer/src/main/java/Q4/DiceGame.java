package Q4;

import java.util.Random;

public class DiceGame {
    private Random dice;
    protected String[] players;
    protected int[] scores;
    
    public DiceGame(String player1, String player2, Random dice) {
        players = new String[] {player1, player2};
        scores = new int[2];
        this.dice = dice;
    }
    protected int roll() {
        return dice.nextInt(6) + 1;
    }
    protected void takeTurn(int p) {
        int r = roll();
        scores[p] += r;
        System.out.println(players[p] + " rolls " + r + " -> " + scores[p]);
    }

    protected boolean hasWon(int p) {
        return scores[p] >= 100;
    }
    
    public String play() {
        int p = 0;
        while (true) {
            takeTurn(p);
            if (hasWon(p)) {
                System.out.println(players[p] + " wins with " + scores[p] + " points!");
                return players[p];
            }
            p = 1 - p;
        }
    }
    
}
