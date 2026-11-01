package com.mycompany.lab04answer;

import java.util.Scanner;

public class Q4Calendar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter a year: ");
        int year = sc.nextInt();
        sc.nextLine();
        if (year <= 0) {
            System.out.println("Invalid year");
            return;
        }
        
        System.out.print("Enter first day of the year: ");
        int firstDay = sc.nextInt();
        sc.nextLine();
        if (firstDay < 0 || firstDay > 6){
            System.out.println("Invalid first day!");
            return;
        }
        
        boolean isLeapYear;
        
        if (year % 400 == 0 || year % 4 == 0 && year % 100 != 0){ 
            isLeapYear = true;
        }
        else {
            isLeapYear = false;
        }
        
        int jan = 31;
        int feb;
        int mar = 31;
        int apr = 30;
        int may = 31;
        int jun = 30;
        int jul = 31;
        int aug = 31;
        
        if (isLeapYear) {
            feb = 29;
        }
        else {
            feb = 28;
        }
        
        int firstDayMay;
        int firstDayAug;
        
        firstDayMay = ( ( (jan + feb + mar + apr) % 7 ) + firstDay);
        if (firstDayMay > 6) {
            firstDayMay -= 7;
        }
        firstDayAug = ( ( (jan + feb + mar + apr + may + jun + jul) % 7 ) + firstDay);
        if (firstDayAug > 6) {
            firstDayAug -= 7;
        }
        int n = 1;
        
        System.out.println("");
        System.out.println("May " + year);
        System.out.println("Sun  Mon  Tue  Wed  Thu  Fri  Sat");
        switch (firstDayMay) {
            case 0 -> {System.out.printf("%3d  ", n);
                        for (int i = 2; i <= may; i++) {
                           if (i % 7 == 0){
                               System.out.printf("%3d  ", i);
                               System.out.println("");
                           }
                           else {
                               System.out.printf("%2d  ", i);
                           }
                        }
            }
            case 1 -> {System.out.printf("%8d  ", n);
                        for (int i = 2; i <= may; i++) {
                           if ((i + 1) % 7 == 0){
                               System.out.printf("%3d  ", i);
                               System.out.println("");
                           }
                           else {
                               System.out.printf("%3d  ", i);
                           }
                        }
            }
            case 2 -> {System.out.printf("%13d  ", n);
                        for (int i = 2; i <= may; i++) {
                           if ((i + 2) % 7 == 0){
                               System.out.printf("%3d  ", i);
                               System.out.println("");
                           }
                           else {
                               System.out.printf("%3d  ", i);
                           }
                        }
            }
            case 3 -> {System.out.printf("%18d  ", n);
                        for (int i = 2; i <= may; i++) {
                           if ((i + 3) % 7 == 0){
                               System.out.printf("%3d  ", i);
                               System.out.println("");
                           }
                           else {
                               System.out.printf("%3d  ", i);
                           }
                        }
            }
            case 4 -> {System.out.printf("%23d  ", n);
                        for (int i = 2; i <= may; i++) {
                           if ((i + 4) % 7 == 0){
                               System.out.printf("%3d  ", i);
                               System.out.println("");
                           }
                           else {
                               System.out.printf("%3d  ", i);
                           }
                        }
            }
            case 5 -> {System.out.printf("%28d  ", n);
                        for (int i = 2; i <= may; i++) {
                           if ((i + 5) % 7 == 0){
                               System.out.printf("%3d  ", i);
                               System.out.println("");
                           }
                           else {
                               System.out.printf("%3d  ", i);
                           }
                        }
            }
            case 6 -> {System.out.printf("%33d  ", n);
                        System.out.println("");
                        for (int i = 2; i <= may; i++) {
                           if ((i + 6) % 7 == 0){
                               System.out.printf("%3d  ", i);
                               System.out.println("");
                           }
                           else {
                               System.out.printf("%3d  ", i);
                           }
                        }
            }
            default -> System.out.println("Invalid");
        }
        
        System.out.println("\n");
        System.out.println("August " + year);
        
        System.out.println("Sun  Mon  Tue  Wed  Thu  Fri  Sat");
        switch (firstDayAug) {
            case 0 -> {System.out.printf("%3d  ", n);
                        for (int i = 2; i <= aug; i++) {
                           if (i % 7 == 0){
                               System.out.printf("%3d  ", i);
                               System.out.println("");
                           }
                           else {
                               System.out.printf("%3d  ", i);
                           }
                        }
            }
            case 1 -> {System.out.printf("%8d  ", n);
                        for (int i = 2; i <= aug; i++) {
                           if ((i + 1) % 7 == 0){
                               System.out.printf("%3d  ", i);
                               System.out.println("");
                           }
                           else {
                               System.out.printf("%3d  ", i);
                           } 
                        }
            }
            case 2 -> {System.out.printf("%13d  ", n);
                        for (int i = 2; i <= aug; i++) {
                           if ((i + 2) % 7 == 0){
                               System.out.printf("%3d  ", i);
                               System.out.println("");
                           }
                           else {
                               System.out.printf("%3d  ", i);
                           }
                        }
            }
            case 3 -> {System.out.printf("%18d  ", n);
                        for (int i = 2; i <= aug; i++) {
                           if ((i + 3) % 7 == 0){
                               System.out.printf("%3d  ", i);
                               System.out.println("");
                           }
                           else {
                               System.out.printf("%3d  ", i);
                           }
                        }
            }
            case 4 -> {System.out.printf("%23d  ", n);
                        for (int i = 2; i <= aug; i++) {
                           if ((i + 4) % 7 == 0){
                               System.out.printf("%3d  ", i);
                               System.out.println("");
                           }
                           else {
                               System.out.printf("%3d  ", i);
                           }
                        }
            }
            case 5 -> {System.out.printf("%28d  ", n);
                        for (int i = 2; i <= aug; i++) {
                           if ((i + 5) % 7 == 0){
                               System.out.printf("%3d  ", i);
                               System.out.println("");
                           }
                           else {
                               System.out.printf("%3d  ", i);
                           }
                        }
            }
            case 6 -> {System.out.printf("%33d  ", n);
                        System.out.println("");
                        for (int i = 2; i <= aug; i++) {
                           if ((i + 6) % 7 == 0){
                               System.out.printf("%3d  ", i);
                               System.out.println("");
                           }
                           else {
                               System.out.printf("%3d  ", i);
                           }
                        }
            }
            default -> System.out.println("Invalid");
            
        }
        sc.close();
    }
}

