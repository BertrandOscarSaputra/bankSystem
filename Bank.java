import java.util.ArrayList;

public class Bank {

    // Menyimpan daftar account
    private ArrayList<Account> accounts;

    // Constructor
    public Bank() {
        accounts = new ArrayList<>();
    }

    // Menambahkan account baru
    public void addAccount(Account account) {
        accounts.add(account);
        System.out.println("Account Successfully Added!");
    }

    // Mencari account berdasarkan nomor rekening
    public Account findAccount(String accountNumber) {
        for (Account acc : accounts) {
            if (acc.getAccountNumber().equals(accountNumber)) {
                return acc;
            }
        }
        return null;
    }

    public void showAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No Account Found.");
            return;
        }

        for (Account acc : accounts) {
            System.out.println(acc);
        }
    }
}
