package Q7;

public class main {
    public static void main(String[] args) {
        double[] tests = {10.11, 10.12, 10.13, 10.14, 10.15, 10.16, 10.17, 10.18, 10.19};
        for (double t : tests) {
            System.out.printf("%.2f -> %.2f%n", t, new Money(t).getAmount());
        }
        Money a = new Money(188.88);
        Money b = new Money(57.32);
        a.display();
        b.display();
        a.add(b).display();
        a.subtract(b).display();
    }
}
