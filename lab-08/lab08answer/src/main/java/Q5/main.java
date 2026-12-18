package Q5;

public class main {
    public static void main(String[] args) {
        Game[] players = {new Game("Aina"), new Game("Ben")};
        Game winner = null;
        int round = 0;
        while (winner == null) {
            round++;
            System.out.print("Round " + round + ":");
            for (int i = 0; i < players.length && winner == null; i++) {
                Game p = players[i];
                int roll = p.move();
                System.out.print(" " + p.getName() + " rolls " + roll + " -> " + p.getPosition());
                if (p.hasWon()) {
                    winner = p;
                }
            }
            System.out.println();
        }
        System.out.println(winner.getName() + " reaches " + winner.getPosition() + " and wins!");
    }
}
