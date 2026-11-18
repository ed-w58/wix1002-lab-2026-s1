package com.mycompany.lab05answer;

import java.util.Scanner;

public class Q6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of row of Pascal Triangle to generate: ");
        int row = sc.nextInt();
        sc.nextLine();
        if (row <= 0) {
            System.out.println("Number of row must be greater than zero!");
            return;
        }
        System.out.println("The Pascal Triangle with " + row + " row(s)");
        int[][] tri = new int [row][row];
        for (int i = 0; i < row; i++) {
            tri[i][0] = 1;
            tri[i][i] = 1;
            for (int c = 1; c < i; c++) {
                tri[i][c] = tri[i - 1][c - 1] + tri[i - 1][c];
            } 
        }
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < row; j++) {
                System.out.printf("%-4d", tri[i][j]);
            }
            System.out.println("");
        }
        
        
        
        sc.close();
    }
}
