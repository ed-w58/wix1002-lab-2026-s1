package Q6;


public class main {
    public static void main(String[] args) {
        BurgerStall s1 = new BurgerStall("B01");
        BurgerStall s2 = new BurgerStall("B02");
        BurgerStall s3 = new BurgerStall("B03");
        s1.sold(12);
        s2.sold(7);
        s1.sold(5);
        s3.sold(20);
        s2.sold(3);
        s1.display();
        s2.display();
        s3.display();
        System.out.println("All stalls: " + BurgerStall.getTotalSold() + " burgers");
    }
}
