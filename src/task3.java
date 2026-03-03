public class task3 {
    public static void main(String[] args) {

        SavingsAccount savings = new SavingsAccount(2000.0);
        System.out.println("Savings Account");
        savings.deposit(500.0);
        savings.withdraw(300.0);
        savings.withdraw(3000.0);   // denied
        System.out.println();

        CheckingAccount checking = new CheckingAccount(150.0);
        System.out.println("Checking Account (overdraft)");
        checking.deposit(100.0);
        checking.withdraw(400.0);  // goes negative
    }
}