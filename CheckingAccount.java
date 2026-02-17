public class CheckingAccount extends Account {

    private double overdraftLimit;

    // Constructor
    public CheckingAccount(String accountNumber, double balance, double overdraftLimit) {
        super(accountNumber, balance);
        this.overdraftLimit = overdraftLimit;
    }

    // Getter & Setter for overdraft limit
    public double getOverdraftLimit() {
        return overdraftLimit;
    }

    public void setOverdraftLimit(double overdraftLimit) {
        if (overdraftLimit >= 0) {
            this.overdraftLimit = overdraftLimit;
        } else {
            System.out.println("Overdraft limit cannot be negative!");
        }
    }

    // Override withdraw with overdraft logic
    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount!");
        } else if (amount > (balance + overdraftLimit)) {
            System.out.println("Withdrawal denied! Amount exceeds balance + overdraft limit.");
            System.out.println("Maximum you can withdraw: " + (balance + overdraftLimit));
        } else {
            balance -= amount;
            System.out.println("Withdrawal of " + amount + " successful!");

            if (balance < 0) {
                System.out.println("WARNING: Account is in overdraft! Current balance: " + balance);
            } else {
                System.out.println("Remaining balance: " + balance);
            }
        }
    }

}
