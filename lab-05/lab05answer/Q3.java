package com.mycompany.lab05answer;

import java.util.Scanner;
import java.util.Random;


public class Q3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        System.out.print("Enter the number of employees: ");
        int n = sc.nextInt();
        int hour = 0;
        int totalHours = 0;
        if (n <= 0) {
            System.out.println("Number of employees must be greater than 0.");
            return;
        }
        System.out.println("Employee\tMon\tTue\tWed\tThu\tFri\tSat\tSun\tTotal");
        for (int i = 0; i < n; i++) {
            int emp = i + 1;
            System.out.printf("%-8s\t", "Emp " + emp);
            for (int j = 0; j < 7; j++) {
                hour = rand.nextInt(1, 9);
                totalHours += hour;
                System.out.printf("%3d\t", hour);
            }
            System.out.printf("%5d%n", totalHours);
        }
        sc.close();
    }
}
