package Q1;


public class Shape {
    private String name;
    private double perimeter;
    private double area;
    
    public Shape(String name) {
        this.name = name;
    }
    
    public String getName() {
        return name;
    }
    
    public double getPerimeter() {
        return perimeter;
    }
    
    public void setPerimeter(double perimeter) {
        this.perimeter = perimeter;
    }
    
    public double getArea () {
        return area;
    }
    
    public void setArea(double area) {
        this.area = area;
    }
    
    public void display() {
        System.out.printf("%s: perimeter %.2f, area %.2f%n", name, perimeter, area);
    }    
}
