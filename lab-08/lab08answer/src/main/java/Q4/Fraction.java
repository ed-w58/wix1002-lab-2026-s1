package Q4;

import java.util.Scanner;

public class Fraction {
    private int numerator;
    private int denominator = 1;
    
    public void input() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Numerator: ");
        setNumerator(sc.nextInt());
        sc.nextLine();
        System.out.print("Denominator: ");
        int denominator = sc.nextInt();
        while (denominator == 0) {
            System.out.print("The denominator cannot be 0. Enter it again: ");
            denominator = sc.nextInt();
            sc.nextLine();
        }
        setDenominator (denominator);
    }
    
    public void setNumerator (int numerator){
        this.numerator = numerator;
    }
    public void setDenominator (int denominator) {
        if (denominator != 0) {
            this.denominator = denominator;
        }
    }
    public int getNumerator() {
        return numerator;
    }
    public int getDenominator() {
        return denominator;
    }
    
    public static int gcd(int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);
        while (b != 0) {
            int remainder = a % b;
            a = b;
            b = remainder;
        }
        return a;
    }
    public void displayReduced () {
        int gcd = gcd(getNumerator(), getDenominator());
        int n = getNumerator() / gcd;
        int d = getDenominator() / gcd;
        if (denominator < 0) {
            n = -n;
            d = -d;
        }
        System.out.println(getNumerator() + "/" + getDenominator() + " in lowest terms: " + n + "/" + d);
    }
}
