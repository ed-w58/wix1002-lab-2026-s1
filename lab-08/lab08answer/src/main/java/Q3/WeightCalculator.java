package Q3;

import java.util.Scanner;

public class WeightCalculator {
    private int age;
    private double height;
    
    public void input() {
        Scanner sc = new Scanner (System.in);
        System.out.print("Age: ");
        age = sc.nextInt();
        sc.nextLine();
        System.out.print("Height (cm): ");
        height = sc.nextInt();
        sc.nextLine();
        sc.close();
    }
    public double recommendedWeight() {
        return (height - 100 + age / 10.0) * 0.9;
    }
    public void display() {
        System.out.println("Age: " + age);
        System.out.println("Height: " + height + " cm");
        System.out.printf("Recommended weight: %.2f kg%n", recommendedWeight());
    }
}
