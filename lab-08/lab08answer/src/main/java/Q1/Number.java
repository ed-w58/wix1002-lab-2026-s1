package Q1;

import java.util.Random;

public class Number {
    private static Random rand = new Random();
    private int[] items;
    public Number() {
        fill(10, 100);
    }
    public Number(int count) {
        fill(count, 100);
    }
    public Number(int count, int max) {
        fill(count, max);
    }
    private void fill(int count, int max) {
        items = new int[count];
        for (int i = 0; i < count; i++) {
            items[i] = rand.nextInt(max + 1);
        }
    }
    public static boolean isPrime(int n) {
        if (n < 2) {
            return false;
        }
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
    
    public static boolean isSquare (int n) {
        int root = (int) (Math.round(Math.sqrt(n)));
        return root * root == n;
    }
    
    public int getMax() {
        int max = items[0];
        for (int num : items) {
            if (num > max) {
                max = num;
            }
        }
        return max;
    }
    public int getMin() {
        int min = items[0];
        for (int num : items) {
            if (num < min) {
                min = num;
            }
        }
        return min;
    }
    public double getAverage() {
        int sum = 0;
        for (int num : items) {
            sum += num;
        }
        return (double) sum / items.length;
    }
    
    private void displayList(String label, String kind) {
        System.out.print(label);
        int shown = 0;
        for (int num : items) {
            boolean show = kind.equals("all") || (kind.equals("even") && num % 2 == 0) || 
                    (kind.equals("prime") && isPrime(num)) || (kind.equals("square") && isSquare(num));
            if (show) {
                System.out.print(" " + num);
                shown++;
            }
        }
        if (shown == 0) {
            System.out.print(" (none)");
        }
        System.out.println("");
    }

    public void display() {
        displayList("Numbers:", "all");
        displayList("Even:   ", "even");
        displayList("Prime:  ", "prime");
        displayList("Square: ", "square");
        System.out.println("Maximum: " + getMax());
        System.out.println("Minimum: " + getMin());
        System.out.printf("Average: %.2f%n", getAverage());
    } 
}
