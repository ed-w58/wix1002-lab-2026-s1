package com.mycompany.lab04answer;

import java.util.Scanner;

public class Q1FactorsOfInteger {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int x = sc.nextInt();
        sc.nextLine();

        if (x > 0) {
            System.out.print("Factors of " + x + " are: 1");
            for (int i = 2; i <= x; i++) {
                if (x % i == 0) {
                    System.out.print(", " + i);
                }
            }
        }
        else {
            System.out.println("Please enter a positive integer!");
        }
        sc.close();
    }
}
