import java.util.Scanner;

public class bankAccount {
    private String accountNumber;
    private int balance;
    public int currentYear = 2026;
    private double interestRate = 1.03;

    public static void main(String[] args) {
        bankAccount account = new bankAccount("123456789");
        Scanner scan = new Scanner(System.in);
        boolean isRunning = true;

        System.out.println("Welcome to the Bank Account Management System");

        while (isRunning) {
            System.out.println("------------------------------");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Apply Interest");
            System.out.println("4. Check Balance");
            System.out.println("5. Exit");
            System.out.println("6. Create Savings account");
            System.out.println("------------------------------");
            System.out.println();
            System.out.print("Choose an option: ");
            int choice = scan.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter amount to deposit: ");
                    int depositAmount = scan.nextInt();
                    account.deposit(depositAmount);
                    System.out.println("Deposit successful. Current balance: " + account.getBalance());
                    break;
                case 2:
                    System.out.print("Enter amount to withdraw: ");
                    int withdrawAmount = scan.nextInt();
                    account.withdraw(withdrawAmount);
                    break;
                case 3:
                    account.applyInterest(scan);
                    break;
                case 4:
                    System.out.println("Current balance: " + account.getBalance());
                    break;
                case 5:
                    isRunning = false;
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }

    }

    public bankAccount(String accountNumber) {
        this.accountNumber = accountNumber;
        balance = 100;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public int getBalance() {
        return balance;
    }

    public void deposit(int amount) {
        balance += amount;
    }

    public void withdraw(int amount) {
        if (amount <= balance) {
            balance -= amount;
        } else {
            System.out.println("Insufficient funds");
        }
    }

    public void applyInterest(Scanner scan) {
        System.out.print("Enter the number of years to apply interest: ");
        int years = scan.nextInt();
        balance = (int) (balance *= Math.pow(interestRate, years));
    }













}