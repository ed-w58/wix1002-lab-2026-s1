package Q1;

import java.util.Scanner;

public class Circle extends Shape {
    private double diameter;
    
    public Circle() {
        super("Circle");
    }
    
    public void input (Scanner sc) {
        System.out.print("Circle diameter: ");
        diameter = sc.nextDouble();
    }
    
    public void compute () {
        double radius = diameter / 2;
        setArea(Math.PI * radius * radius);
        setPerimeter(Math.PI * diameter);
    }
    
}
