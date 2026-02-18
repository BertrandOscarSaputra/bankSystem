import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            Bank bank = new Bank();
            int choice;

            do {
            System.out.println("=== BANK SYSTEM ===");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. Show Accounts");
            System.out.println("0. Exit");
            System.out.print("Pilih menu: ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("Select Account Type:");
                    System.out.println("1. Savings Account");
                    System.out.println("2. Checking Account");
                    System.out.print("Choice: ");
                    int type = input.nextInt();
                    input.nextLine();

                    System.out.print("Account Number: ");
                    String accNum = input.nextLine();
                    System.out.print("Initial Balance: ");
                    double bal = input.nextDouble();
                    input.nextLine();

                    if (type == 1) {
                        bank.addAccount(new SavingsAccount(accNum, bal));
                    } else if (type == 2) {
                        System.out.print("Overdraft Limit: ");
                        double odLimit = input.nextDouble();
                        input.nextLine();
                        bank.addAccount(new CheckingAccount(accNum, bal, odLimit));
                    } else {
                        System.out.println("Invalid account type!");
                    }
                    break;

                case 2:
                    System.out.print("Account Number: ");
                    accNum = input.nextLine();
                    System.out.print("Amount: ");
                    double dep = input.nextDouble();
                    input.nextLine();
                    Account acc = bank.findAccount(accNum);
                    if (acc != null) acc.deposit(dep);
                    else System.out.println("Account not found!");
                    break;

                case 3:
                    System.out.print("Account Number: ");
                    accNum = input.nextLine();
                    System.out.print("Amount: ");
                    double wd = input.nextDouble();
                    input.nextLine();
                    acc = bank.findAccount(accNum);
                    if (acc != null) acc.withdraw(wd);
                    else System.out.println("Account not found!");
                    break;

                case 4:
                    System.out.print("Account Number: ");
                    accNum = input.nextLine();
                    acc = bank.findAccount(accNum);
                    if (acc != null)
                        System.out.println("Balance: " + acc.getBalance());
                    else
                        System.out.println("Account not found!");
                    break;

                case 5:
                    bank.showAllAccounts();
                    break;

                case 0:
                    System.out.println("Thank You");
                    break;

                default:
                    System.out.println("Invalid Option");
            }
        } while (choice != 0);
        }
    }
}
