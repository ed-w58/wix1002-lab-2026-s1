package com.mycompany.lab04answer;

import java.util.Scanner;

public class Q6CountDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter an integer: ");
        long x = sc.nextLong();
        sc.nextLine();
        if (x < 0) {
            System.out.println("Enter a positive integer!");
            return;
        }
        int count = 0;
        while (x != 0) {
            count++;
            x = x / 10;
        }

        System.out.println("Number of digits: " + count);
        
        sc.close();
    }
}
