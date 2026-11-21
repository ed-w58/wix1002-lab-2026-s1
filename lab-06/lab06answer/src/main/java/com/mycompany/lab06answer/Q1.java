package com.mycompany.lab06answer;


public class Q1 {
    public static int tri (int x) {
        int sum = 0;
        for (int i = 1; i <= x; i++) {
            sum += i;
        }
        return sum;
    }

    public static void main(String[] args) {
        System.out.println("The first 20 triangular numbers");
        for (int j = 1; j <= 20; j++) {
            System.out.printf("%5d", tri(j));
            if (j % 10 == 0) {
                System.out.println("");
            }
        }
    }
}
