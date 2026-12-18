package Q2;

public class BankAccount {
    private String name;
    private String id;
    private double balance;
    
    public BankAccount (String name, String id, double deposit) {
        this.name = name;
        this.id = id;
        balance = deposit > 0 ? deposit : 0.0;
    }
    
    public void deposit (double deposit) {
        if (deposit <= 0) {
            System.out.println("A deposit must be more than RM 0.00.");
        } 
        else {
            balance += deposit;
            System.out.printf("Deposited RM %.2f%n", deposit);
        }
    }
    public void withdraw (double amount) {
        if (amount <= 0) {
            System.out.println("A withdrawal must be more than RM 0.00.");
        } 
        else if (amount > balance) {
            System.out.printf("Cannot withdraw RM %.2f: the balance is only RM %.2f%n", amount, balance);
        }
        else {
            balance -= amount;
            System.out.printf("Withdrew RM %.2f%n", amount);
        }
    }
    public double getBalance() {
        return balance;
    }
    public void displayBalance() {
        System.out.printf("%s (%s): current balance RM %.2f%n", name, id, balance);
    }
}
