package com.mycompany.lab06answer;

import java.util.Scanner;

public class Q2 {
    
    public static void print(int y) {
        for (int i = 0; i < y; i++) {
            System.out.print("*");
        }
        System.out.println("");
    }
    public static void tri(int x){
        for (int i = 1; i <= x; i++) {
            print(i);
        }
    }
    public static void centredTri(int x){
        for (int i = 1; i <= x; i++) {
            for (int j = x - i; j > 0; j--) {
                System.out.print(" ");
            }
            int total = 2 * i - 1;
            print(total);
        }
    }    
    public static void diamond(int x){
        centredTri(x);
        for (int i = x - 1; i > 0; i--) {
            for (int j = 1; j <= x - i; j++) {
                System.out.print(" ");
            }
            int total = 2 * i - 1;
            print(total);
        }
    }    
    
    
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size: ");
        int size = sc.nextInt();
        sc.nextLine();
        if (size < 1) {
            System.out.println("The size must be at least 1.");
            return;
        }        
        System.out.println("Triangle");
        tri(size);
        System.out.println("Centred triangle");
        centredTri(size);
        System.out.println("Diamond");
        diamond(size);  
        
        sc.close();
    }
}
