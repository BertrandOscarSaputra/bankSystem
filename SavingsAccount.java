public class SavingsAccount extends Account {

    private static final double MINIMUM_BALANCE = 50.0;

    public SavingsAccount(String accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount!");
        } else if ((balance - amount) < MINIMUM_BALANCE) {
            System.out.println("Withdrawal denied! Minimum balance of " + MINIMUM_BALANCE + " must be maintained.");
            System.out.println("Maximum you can withdraw: " + (balance - MINIMUM_BALANCE));
        } else {
            balance -= amount;
            System.out.println("Withdrawal of " + amount + " successful!");
            System.out.println("Remaining balance: " + balance);
        }
    }

}
