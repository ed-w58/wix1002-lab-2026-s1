package com.mycompany.lab06answer;

public class Q6 {
    public static boolean isPalindromicPrime(int x) {
        for (int i = 2; i <= Math.sqrt(x); i++) {
            if (x % i == 0) {
                return false;
            }
        }
        int hold = x;
        int reversed = 0;
        while (x != 0) {
            reversed = reversed * 10 + x % 10;
            x /= 10;
        }
        return hold == reversed;
    }
    public static boolean isEmirps(int x) {
        for (int i = 2; i <= Math.sqrt(x); i++) {
            if (x % i == 0) {
                return false;
            }
        }
        int hold = x;
        int reversed = 0;
        while (x != 0) {
            reversed = reversed * 10 + x % 10;
            x /= 10;
        }
        if (reversed == hold) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(reversed); i++) {
            if (reversed % i == 0) {
                return false;
            }
        }
        return true;
    }
    
    public static void main(String[] args) {
        int palindromicCount = 1;
        int emirpsCount = 1;
        System.out.println("The first 20 palindromic primes");
        for (int i = 2; palindromicCount <= 20; i++) {
            if (isPalindromicPrime(i)) {
                System.out.printf("%6d", i);
                if (palindromicCount % 10 == 0) {
                    System.out.println("");
                }
                palindromicCount++;
            }
        }
        System.out.println("The first 20 emirps");
        for (int i = 2; emirpsCount <= 20; i++) {
            if (isEmirps(i)) {
                System.out.printf("%6d", i);
                if (emirpsCount % 10 == 0) {
                    System.out.println("");
                }
                emirpsCount++;
            }
        }
    }
}
