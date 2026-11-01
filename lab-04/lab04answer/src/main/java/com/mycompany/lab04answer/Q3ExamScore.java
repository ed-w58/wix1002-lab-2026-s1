package com.mycompany.lab04answer;

import java.util.Scanner;

public class Q3ExamScore {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int sum = 0;
        int count = 1;
        int score;
        double sumOfSquares = 0;
        
        System.out.print("Enter a score: ");
        score = sc.nextInt();
        sc.nextLine();
        if (score < 0) {
            System.out.println("No scores entered!");
            return;
        }
        if (score > 100) {
            System.out.println("Scores can't exceed 100!");
            return;
        }
        int min = score;
        sum += score;
        int max = score;
        sumOfSquares += (score * score);
        
        while (score >= 0 && score <= 100) {
            System.out.print("Enter a score: ");
            score = sc.nextInt();
            sc.nextLine();
            
            if (score < 0){
                break;
            }
            else if (score > 100) {
                System.out.println("Scores can't exceed 100!");
                return;
            }
            
            sumOfSquares += (score * score);
            
            if (score < min && score >= 0) {
                min = score;
            }
            else if (score > max && score <= 100) {
                max = score;
            }
            sum += score;
            count++;
        }

        double avg = (double) sum / count;
        

        if (count <= 1) {
            System.out.println("Enter at least two scores!");
        }
        else {
            double Var = (sumOfSquares - (double) sum * sum / count) / (count - 1);
            System.out.printf("%.2f%n", Var);
            System.out.printf("Average: %.2f%n", avg);
            System.out.println("Minimum Score: " + min);
            System.out.println("Maximum Score: " + max);
            System.out.printf("Standard Deviation: %.2f%n", Math.sqrt(Var));
        }
        sc.close();
    }
}
