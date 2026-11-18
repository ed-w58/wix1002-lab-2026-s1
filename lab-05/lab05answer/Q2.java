package com.mycompany.lab05answer;

import java.util.Random;

public class Q2 {
    public static void main(String[] args) {
        Random rand = new Random();
        int count = 0;
        int hold;
        boolean same;
        int[] number = new int[10];
        while (count < 10) {
            same = false;
            hold = rand.nextInt(21);
            for (int i = 0; i < count; i++) {
                if (hold == number[i]) {
                    same = true;
                    break;
                }
            }
            if (!same) {
                number[count] = hold;
                count++;
            }
        }
        System.out.println("10 non-duplicate random integers within 0 to 20");
        for (int i = 0; i < number.length; i++) {
            if (i == 0) {
                System.out.print(number[0]);
                
            }
            else {
                System.out.print(", " + number[i]);
            }
        }
    }
}
