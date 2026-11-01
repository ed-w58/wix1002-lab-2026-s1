package com.mycompany.lab04answer;

import java.util.Random;

public class Q8PrimeNumbers {
    public static void main(String[] args) {
        Random rand = new Random();
        final int n = rand.nextInt(101);
        int count = 0;
        if (n == 0) {
            System.out.println("No prime numbers!");
            return;
        }
        if (n == 1) {
            System.out.print("Prime numbers for the first " + n + " are 2");
            return;
        }
        if (n > 1) {
            count++;
            System.out.print("Prime numbers for the first " + n + " are 2");
        }    
        while (count < n){
            for (int i = 3; i < 600; i++) {
                if (count < n){
                    for (int j = 2; j < i; j++) {
                        if (i % j == 0) {
                            break;
                        }
                        else if (j + 1 == i) {
                        System.out.print(", " + i);
                        count++;           
                        }
                    }
                }
            }
        }
        System.out.println("");
        System.out.println(count);
    }
}
