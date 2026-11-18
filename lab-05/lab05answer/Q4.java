package com.mycompany.lab05answer;

public class Q4 {
    public static void main(String[] args) {
        int[][] matrix = {{1, 5, 7}, {3, 6, 9}, {5, 3, 8}};
        int[][] reversed = new int[3][3];
        int n = matrix.length;
        System.out.println("3 by 3 Matrix");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println("");
        }
        System.out.println("After rotates 90 degrees clockwise");
        for(int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                reversed[i][n - 1 - j] = matrix[j][i];
                
            }
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(reversed[i][j] + " ");
            }
            System.out.println("");
        }
    }
}
