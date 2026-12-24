package Q1;
import java.util.Scanner;

public class Square extends Shape {
    
    private double side;
    
    public Square () {
        super("Square");
    }
    
    public void input(Scanner sc) {
        System.out.print("Square side length: ");
        side = sc.nextDouble();
    }
    
    public void compute() {
        setPerimeter(4 * side);
        setArea(side * side);
    }
}
