import java.util.HashMap;

public class Bank {

    private final HashMap<Integer, Account> accounts;

    public Bank() {
        accounts = new HashMap<>();
    }

    public void createAccount(int accountNumber, String name, int pin) {

        if (accounts.containsKey(accountNumber)) {
            System.out.println("Account already exists.");
            return;
        }

        Account newAccount = new Account(accountNumber, name, pin);
        accounts.put(accountNumber, newAccount);

        System.out.println("Account created successfully!");
    }

    public Account login(int accountNumber, int pin) {

        Account account = accounts.get(accountNumber);

        if (account != null && account.checkPin(pin)) {
            System.out.println("Login successful!");
            return account;
        }

        System.out.println("Invalid account number or PIN.");
        return null;
    }

    public void deposit(Account account, double amount) {
        account.deposit(amount);
        account.addTransaction(new Transaction("Deposit", amount));
        System.out.println("Deposit successful.");
    }

    public void withdraw(Account account, double amount) {

        boolean success = account.withdraw(amount);

        if (success) {
            account.addTransaction(new Transaction("Withdraw", amount));
            System.out.println("Withdrawal successful.");
        } else {
            System.out.println("Insufficient balance.");
        }
    }

    public void checkBalance(Account account) {
        System.out.println("Current Balance: " + account.getBalance());
    }

    public void transferMoney(Account fromAccount, int toAccountNumber, double amount) {

        Account toAccount = accounts.get(toAccountNumber);

        if (toAccount == null) {
            System.out.println("Receiver account not found.");
            return;
        }

        if (fromAccount.withdraw(amount)) {

            toAccount.deposit(amount);

            fromAccount.addTransaction(new Transaction("Transfer Sent", amount));
            toAccount.addTransaction(new Transaction("Transfer Received", amount));

            System.out.println("Money transferred successfully.");
        } else {
            System.out.println("Insufficient balance.");
        }
    }

    public void showTransactionHistory(Account account) {
        account.showTransactionHistory();
    }
}