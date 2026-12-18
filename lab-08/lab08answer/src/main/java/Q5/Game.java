package Q5;

import java.util.Random;

public class Game {
    private static Random rand = new Random();
    private String name;
    private int position = 0;
    
    public Game (String name) {
        this.name = name;
    }
    
    public int move() {
        int roll = rand.nextInt(6) + 1;
        position += roll;
        return roll;
    }
    public String getName() {
        return name;
    }
    public int getPosition() {
        return position;
    }
    
    public boolean hasWon() {
        return position >= 100;
    }
}
