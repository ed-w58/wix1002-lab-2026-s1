package com.mycompany.lab04answer;

import java.util.Random;

public class Q5DiceGame {
    public static void main(String[] args) {
        Random rand = new Random();
        int p1 = 0;
        int p2 = 0;
        int roll1;
        int roll2;

        do {
            boolean rollAgain1 = true;
            boolean rollAgain2 = true;
            while (rollAgain1) {
                roll1 = rand.nextInt(1, 7);
                p1 += roll1;
                if (roll1 == 6 && p1 < 100) {
                    rollAgain1 = true;
                }
                else {
                    rollAgain1 = false;
                }
            }
            if (p1 > 100) {
                break;
            }
            while (rollAgain2) {
                roll2 = rand.nextInt(1, 7);
                p2 += roll2;
                if (roll2 == 6 && p2 < 100) {
                    rollAgain2 = true;
                }
                else {
                    rollAgain2 = false;
                }
            }
        } while (p1 < 100 && p2 < 100);
        
        System.out.println("Player 1 scores " + p1 + ".");
        System.out.println("Player 2 scores " + p2 + ".");
        if (p1 >= 100) {
            System.out.println("Player 1 wins!");
        }
        else {
            System.out.println("Player 2 wins!");
        }
    }
}
