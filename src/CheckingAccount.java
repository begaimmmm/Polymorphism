public class CheckingAccount extends Account {

    CheckingAccount(double balance) {
        super(balance);
    }

    @Override
    void withdraw(double amount) {
        balance -= amount;
        System.out.println("Withdrew: $" + amount + " | Balance: $" + balance + " (overdraft allowed)");
    }
}
