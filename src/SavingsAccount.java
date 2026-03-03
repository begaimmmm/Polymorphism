public class SavingsAccount extends Account {

    SavingsAccount(double balance) {
        super(balance);
    }

    @Override
    void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Denied! Not enough funds. Balance: $" + balance);
        } else {
            balance -= amount;
            System.out.println("Withdrew: $" + amount + " | Balance: $" + balance);
        }
    }
}
