package com.mycompany.lab04answer;

import java.util.Scanner;

public class Q7MortgageLoan {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter principal amount: ");
        int P = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter interest in %: ");
        int i = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter total number of month: ");
        int N = sc.nextInt();
        sc.nextLine();
        
        if (P < 0 || i < 0 || N < 0) {
            System.out.println("Principal, interest and months must be positive!");
            return;
        }
        
        double totalInterest = 0;
        double M = (P * i / 12.0 / 100.0) / (1.0 - Math.pow(1.0 + i / 12.0 / 100.0, -N));
        System.out.println("Month\tMonthly Payment\t\tPrincipal\tInterest\tUnpaid Balance\t\tTotal Interest");
        for (int n = 1; n <= N; n++) {
            System.out.printf("%5d\t", n);
            System.out.printf("%15.2f\t\t", M);
            double C = M * Math.pow(1.0 + i / 12.0 / 100.0, -1.0 - N + n);
            double L = (double) M - C;
            double R = (double) (L / (i / 12.0 / 100.0)) - C;
            totalInterest += L;
            System.out.printf("%9.2f\t", C);
            System.out.printf("%8.2f\t", L);
            System.out.printf("%14.2f\t\t", R);
            System.out.printf("%14.2f%n", totalInterest);
        }
        sc.close();

    }
}
