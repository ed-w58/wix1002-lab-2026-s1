package com.mycompany.lab06answer;

import java.util.Scanner;
import java.util.Random;
public class Q5 {
    public static boolean isCorrect(int a, int b, int guess) {
        return guess == a * b;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        Random rand = new Random();
        int score = 0;
        while (true) {
            System.out.println("Enter negative number to quit.");
            int x = rand.nextInt(13);
            int y = rand.nextInt(13);
            System.out.printf("%d x %d = ", x, y);
            int guess = sc.nextInt();
            sc.nextLine();
            if (guess < 0) {
                break;
            }
            if (isCorrect(x, y, guess)) {
                score++;
            }
        }
        System.out.println("Your Score is " + score);

        sc.close();
    }
}
