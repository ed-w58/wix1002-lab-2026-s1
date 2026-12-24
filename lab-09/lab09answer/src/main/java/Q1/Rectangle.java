package Q1;
import java.util.Scanner;

public class Rectangle extends Shape {
    private double length;
    private double width;
    
    public Rectangle () {
        super("Rectangle");
    }
    
    public void input(Scanner sc) {
        System.out.print("Rectangle length: ");
        length = sc.nextDouble();
        System.out.print("Rectangle width: ");
        width = sc.nextDouble();
    }
    
    public void compute() {
        setPerimeter(2 * (length + width));
        setArea(length * width);
    }
}
