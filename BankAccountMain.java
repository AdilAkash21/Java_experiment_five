import java.util.Scanner;

public class BankAccountMain {


    // Custom Exception

    public static class InsufficientBalanceException extends Exception {
        public InsufficientBalanceException(String message) {
            super(message);
        }
    }

    // BankAccount Class

    public static class BankAccount {
        private String id;
        private String ownerName;
        private double balance;

        public BankAccount(String id, String ownerName, double balance) {
            this.id = id;
            this.ownerName = ownerName;
            this.balance = balance;
        }

        // Getters
        public String getId() {
            return id;
        }

        public String getOwnerName() {
            return ownerName;
        }

        public double getBalance() {
            return balance;
        }

        // Deposit
        public void deposit(double amount) {
            if (amount <= 0) {
                throw new IllegalArgumentException("Deposit amount must be positive.");
            }
            balance += amount;
            System.out.println("Deposited: " + amount + " | New Balance: " + balance);
        }

        // Withdraw
        public void withdraw(double amount) throws InsufficientBalanceException {
            if (amount <= 0) {
                throw new IllegalArgumentException("Withdrawal amount must be positive.");
            }
            if (amount > balance) {
                throw new InsufficientBalanceException(
                    "Not enough balance. Current balance: " + balance
                );
            }
            balance -= amount;
            System.out.println("Withdrew: " + amount + " | New Balance: " + balance);
        }

        // Print info
        public void printInfo() {
            System.out.println("Account ID: " + id);
            System.out.println("Owner: " + ownerName);
            System.out.println("Balance: " + balance);
        }
    }


    // MAIN METHOD (Interactive)

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        BankAccount account = new BankAccount("A101", "Adil", 1000);

        System.out.println("----- Initial Info -----");
        account.printInfo();

        while (true) {
            System.out.println("\nChoose an action:");
            System.out.println("1) Deposit");
            System.out.println("2) Withdraw");
            System.out.println("3) Print Info");
            System.out.println("4) Exit");
            System.out.print("Your choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter deposit amount: ");
                    double d = sc.nextDouble();
                    try {
                        account.deposit(d);
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case 2:
                    System.out.print("Enter withdrawal amount: ");
                    double w = sc.nextDouble();
                    try {
                        account.withdraw(w);
                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    } catch (InsufficientBalanceException e) {
                        System.out.println("Balance issue: " + e.getMessage());
                    }
                    break;

                case 3:
                    account.printInfo();
                    break;

                case 4:
                    System.out.println("Exiting... Final balance:");
                    account.printInfo();
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
