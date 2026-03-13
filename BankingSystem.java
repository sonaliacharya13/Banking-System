import java.util.Scanner;

public class BankingSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();

        while (true) {

            System.out.println("\n===== Banking System =====");
            System.out.println("1. Create Account");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1 -> {
                    System.out.print("Enter Account Number: ");
                    int accNo = sc.nextInt();

                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Set PIN: ");
                    int pin = sc.nextInt();

                    bank.createAccount(accNo, name, pin);
                }

                case 2 -> {

                    System.out.print("Enter Account Number: ");
                    int loginAcc = sc.nextInt();

                    System.out.print("Enter PIN: ");
                    int loginPin = sc.nextInt();

                    Account account = bank.login(loginAcc, loginPin);

                    if (account != null) {

                        while (true) {

                            System.out.println("\n1. Deposit");
                            System.out.println("2. Withdraw");
                            System.out.println("3. Check Balance");
                            System.out.println("4. Transaction History");
                            System.out.println("5. Transfer Money");
                            System.out.println("6. Logout");

                            System.out.print("Choose option: ");
                            int option = sc.nextInt();

                            switch (option) {

                                case 1 -> {
                                    System.out.print("Enter amount: ");
                                    double amount = sc.nextDouble();
                                    bank.deposit(account, amount);
                                }

                                case 2 -> {
                                    System.out.print("Enter amount: ");
                                    double amount = sc.nextDouble();
                                    bank.withdraw(account, amount);
                                }

                                case 3 -> bank.checkBalance(account);

                                case 4 -> bank.showTransactionHistory(account);

                                case 5 -> {
                                    System.out.print("Enter receiver account number: ");
                                    int receiver = sc.nextInt();

                                    System.out.print("Enter amount: ");
                                    double amount = sc.nextDouble();

                                    bank.transferMoney(account, receiver, amount);
                                }

                                case 6 -> {
                                    System.out.println("Logged out successfully.");
                                    break;
                                }

                                default -> System.out.println("Invalid option.");
                            }

                            if (option == 6) {
                                break;
                            }
                        }
                    }
                }

                case 3 -> {
                    System.out.println("Thank you for using the banking system.");
                    sc.close();
                    return;
                }

                default -> System.out.println("Invalid choice.");
            }
        }
    }
}
