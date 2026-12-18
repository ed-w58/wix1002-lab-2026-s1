package Q6;


public class BurgerStall {
    private static int totalSold = 0;     
    private String id;
    private int burgersSold;              

    public BurgerStall(String id) {
        this.id = id;
        burgersSold = 0;
    }

    public void sold(int burgers) {
        if (burgers > 0) {
            burgersSold += burgers;
            totalSold += burgers;
        }
    }

    public String getId() {
        return id;
    }

    public int getBurgersSold() {
        return burgersSold;
    }

    public static int getTotalSold() {
        return totalSold;
    }

    public void display() {
        System.out.println("Stall " + id + ": " + burgersSold + " burgers");

    }
}