package com.mycompany.lab06answer;


public class Q4 {
    public static int gcd(int x, int y) {
        if (x > y && y != 0) {
            if (x % y == 0) {
                return y;
            }
            else {
                return x % y;
            }
        }
        else if (x < y && x != 0) {
            if (y % x == 0) {
                return x;
            }
            else {
                return y % x;
            }
        }
        else {
            return -1;
        }
    }
    
    public static void main(String[] args) {
        System.out.println("GCD(24, 8) = " + gcd(24, 8));
        System.out.println("GCD(200, 625) = " + gcd(200, 625));
    }
}
