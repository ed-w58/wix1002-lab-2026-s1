package Q4;

import java.util.Random;

public class DiceGameTester {
    public static void main(String[] args) {
        Random dice = args.length > 0 ? new Random(Long.parseLong(args[0])) : new Random();

        System.out.println("=== Game 1: two dice, doubles roll again, 100 or more wins ===");
        DiceGame game1 = new TwoDiceGame("Aina", "Ben", dice);
        game1.play();

        System.out.println();
        System.out.println("=== Game 2: one dice, 6 rolls again, exactly 100 wins ===");
        DiceGame game2 = new OneDiceGame("Aina", "Ben", dice);
        game2.play();
    }
}
