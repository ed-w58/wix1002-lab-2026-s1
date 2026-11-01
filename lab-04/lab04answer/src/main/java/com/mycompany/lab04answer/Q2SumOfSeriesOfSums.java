package com.mycompany.lab04answer;

import java.util.Scanner;

public class Q2SumOfSeriesOfSums {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int n = sc.nextInt();
        sc.nextLine();
        int sum = 0;
        int inside = 0;
        int previous = 0;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                inside += j;
            }
            sum = inside + previous;
            previous = sum;
            inside = 0;
        }
        System.out.println("Sum: " + sum);
        sc.close();
    }
}
