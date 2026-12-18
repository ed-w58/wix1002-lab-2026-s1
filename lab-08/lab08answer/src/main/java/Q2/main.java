package Q2;

public class main {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount("Nur Aina", "040506-14-1234", 500);
        acc.displayBalance();
        acc.deposit(250.50);
        acc.withdraw(1000);
        acc.withdraw(120);
        acc.deposit(-5);
        acc.displayBalance();
    }
}
