package com.mycompany.lab06answer;
import java.util.Random;

public class Q3 {
    public static int reverse(int x) {
        int reversed = 0;
        while (x > 0) {
            reversed = reversed * 10 + x % 10;
            x /= 10;
        }
        return reversed;
    }
    public static int[] reverseList(int[] values) {
        int[] reversedList = new int[10];
        for (int i = 0; i < values.length; i++) {
            reversedList[i] = reverse(values[i]);
        }
        return reversedList;
    }

    public static void main(String[] args) {
        Random rand = new Random();
        int[] numbers = new int[10];
        System.out.print("Before: ");
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = rand.nextInt(10000);
            System.out.print(numbers[i] + " ");
        }
        System.out.println("");
        System.out.print("After: ");

        int[] reversedList = reverseList(numbers);
        for (int i = 0; i < 10; i++) {
            System.out.print(reversedList[i] + " ");
        }
        System.out.println("");
    }
}
