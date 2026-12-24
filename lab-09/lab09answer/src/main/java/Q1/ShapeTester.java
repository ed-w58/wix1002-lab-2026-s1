package Q1;
import java.util.Scanner;


public class ShapeTester {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        Rectangle r = new Rectangle();
        r.input(sc);
        r.compute();
        
        Square s = new Square();
        s.input(sc);
        s.compute();
        
        Circle c = new Circle();
        c.input(sc);
        c.compute();
        
        r.display();
        s.display();
        c.display();
        
    }
}
