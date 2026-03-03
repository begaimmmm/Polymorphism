public class Account {
    double balance;

    Account(double balance) {
        this.balance = balance;
    }

    void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: $" + amount + " | Balance: $" + balance);
    }

    void withdraw(double amount) {
        balance -= amount;
        System.out.println("Withdrew: $" + amount + " | Balance: $" + balance);
    }
}
