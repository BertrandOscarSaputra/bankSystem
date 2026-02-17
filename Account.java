public abstract class Account implements Transaction {

    // Encapsulation
    protected String accountNumber;
    protected double balance;

    // Constructor
    public Account(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    // Getter
    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    // Implemented method from interface
    @Override
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful!");
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    // Abstract method (must be overridden)
    @Override
    public abstract void withdraw(double amount);

    // Override toString agar tampil informasi akun yang benar
    @Override
    public String toString() {
        return "[" + this.getClass().getSimpleName() + "] Account Number: " + accountNumber + ", Balance: " + balance;
    }

}
