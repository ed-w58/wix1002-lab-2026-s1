package Q7;

public class Money {
    private static final int[] values = {10000, 5000, 1000, 500, 100, 50, 20, 10, 5};
    private static final String[] names = {"RM100", "RM50", "RM10", "RM5", "RM1",
                                           "50 sen", "20 sen", "10 sen", "5 sen"};
    private int sen;
    
    public Money(double amount) {
        sen = round ((int) Math.round(amount * 100));
    }
    public static int round (int s) {
        int last = s % 10;
        int base = s - last;
        if (last <= 2) {
            return base;
        }
        else if (last <= 7) {
            return base + 5;
        }
        else {
            return base + 10;
        }
        
    }
    public double getAmount() {
        return sen / 100.0;
    }
    public Money add (Money other) {
        return new Money((sen + other.sen) / 100.0);
    }
    public Money subtract (Money other) {
        return new Money((sen - other.sen) / 100.0);
    }
    public void display () {
        System.out.printf("RM %.2f:", getAmount());
        int count = 0;
        int left = sen;
        for (int i = 0; i < values.length; i++) {
            count = left / values[i];
            if (count > 0) {
                System.out.printf("  %s x %d", names[i], count);
                left -= count * values[i];
            }
        }
        System.out.println("");
    }
}
