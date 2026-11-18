package com.mycompany.lab05answer;

import java.util.Random;
import java.util.Scanner;

public class Q5 {
    public static void main(String[] args) {
        Random rand = new Random();
        Scanner sc = new Scanner(System.in);
        System.out.println("A list of 20 random integer within 0 to 100");
        int[] numbers = new int[20];
        for (int i = 0; i < 20; i++){
            numbers[i] = rand.nextInt(101);
            if (i == 0) {
                System.out.print(numbers[0]);
            }
            else {
                System.out.print(", " + numbers[i]);
            } 
        }
        System.out.println("");
        System.out.println("Array in descending order");
        int hold = 0;
        int[] descending = new int[20];
        for (int i = 0; i < descending.length; i++) {
            descending[i] = numbers[i];
        }
        for (int i = 1; i < descending.length; i++) {
            for (int j = 0; j < descending.length - i; j++) {
                if (descending[j] < descending[j + 1]) {
                    hold = descending[j];
                    descending[j] = descending[j + 1];
                    descending[j + 1] = hold;
                }
            }
        }
        for (int i = 0; i < 20; i++){
            if (i == 0) {
                System.out.print(descending[0]);
            }
            else {
                System.out.print(", " + descending[i]);
            } 
        }
        System.out.println("");
        System.out.print("Enter a number to search: ");
        int search = sc.nextInt();
        sc.nextLine();
        if (search < 0 || search > 100) {
            System.out.println("Number to search must be from 0-100!");
            return;
        }
        int linear = 0;
        boolean linearFound = false;
        boolean binaryFound = false;
        for (int i = 0; i < numbers.length; i++) {
            linear++;
            if (numbers[i] == search) {
                System.out.println(search + " found");
                System.out.println("Linear Search - " + linear + " loop(s)");
                linearFound = true;
                break;
            }
        }
        if (!linearFound) {
            System.out.println(search + " not found");
        }
        int mid = 0;
        int high = numbers.length - 1;
        int low = 0;
        int binary = 0;
        while (low <= high) {
            binary++;
            mid = (low + high) / 2;
            if (descending[mid] == search) {
                System.out.println(search + " found");
                System.out.println("Binary Search - " + binary + " loop(s)");
                binaryFound = true;
                break;
            }
            else if (search < descending[mid]) {
                low = mid + 1;
            }
            else if (search > descending[mid]) {
                high = mid - 1;
            }
            
        }
        if (!binaryFound) {
            System.out.println(search + " not found");
        }
        
        sc.close();
    }
}
