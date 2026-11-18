package com.mycompany.lab05answer;

import java.util.Scanner;
import java.util.Random;

public class Q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        System.out.print("Enter the number of students: ");
        int N = sc.nextInt();
        if (N <= 0) {
            System.out.println("Number of students must be greater than 0!");
            return;
        }
        sc.nextLine();
        int[] scores = new int[N];
        int highest = 0;
        int lowest = 100;
        int total = 0;
        System.out.println("List of scores");
        for (int i = 0; i < N; i++) {
            scores[i] = rand.nextInt(101);
            if (i == 0) {
                System.out.print(scores[0]);
            }else {
                System.out.print(", " + scores[i]);
            }
            if (scores[i] >= highest){
                highest = scores[i];
            }
            if (scores[i] < lowest){
                lowest = scores[i];
            }
            total += scores[i];
        }
        System.out.println("");
        System.out.println("Highest score: " + highest);
        System.out.println("Lowest score: " + lowest);
        double average = total / scores.length;
        
        System.out.printf("Average score: %.2f", average);
        
        
        sc.close();
    }
}
