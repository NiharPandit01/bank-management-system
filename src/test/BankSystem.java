package test;


import java.util.ArrayList;
import java.util.Scanner;

public class BankSystem {

    static ArrayList<BankAccount> accounts = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== BANK SYSTEM =====");
            System.out.println("1. Create Account");
            System.out.println("2. View Accounts");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. Transfer");
            System.out.println("6. Apply Interest");
            System.out.println("7. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> createAccount();
                case 2 -> viewAccounts();
                case 3 -> deposit();
                case 4 -> withdraw();
                case 5 -> transfer();
                case 6 -> applyInterest();
                case 7 -> {
                    System.out.println("Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid choice");
            }
        }
    }

    static BankAccount findAccount(int accNo) {
        for (BankAccount acc : accounts) {
            if (acc.accNo == accNo) {
                return acc;
            }
        }
        return null;
    }

    static void createAccount() {
        System.out.print("Enter name: ");
        String name = sc.next();

        System.out.print("Enter initial deposit: ");
        double deposit = sc.nextDouble();

        System.out.print("Enter account number: ");
        int accNo = sc.nextInt();

        accounts.add(new BankAccount(name, deposit, accNo));
        System.out.println("Account created successfully!");
    }

    static void viewAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts found");
            return;
        }

        for (BankAccount acc : accounts) {
            System.out.println(acc);
        }
    }

    static void deposit() {
        System.out.print("Enter account number: ");
        int accNo = sc.nextInt();

        BankAccount acc = findAccount(accNo);
        if (acc != null) {
            System.out.print("Enter amount: ");
            acc.deposit(sc.nextDouble());
        } else {
            System.out.println("Account not found");
        }
    }

    static void withdraw() {
        System.out.print("Enter account number: ");
        int accNo = sc.nextInt();

        BankAccount acc = findAccount(accNo);
        if (acc != null) {
            System.out.print("Enter amount: ");
            acc.withdraw(sc.nextDouble());
        } else {
            System.out.println("Account not found");
        }
    }

    static void transfer() {
        System.out.print("From account: ");
        int fromAcc = sc.nextInt();

        System.out.print("To account: ");
        int toAcc = sc.nextInt();

        BankAccount from = findAccount(fromAcc);
        BankAccount to = findAccount(toAcc);

        if (from != null && to != null) {
            System.out.print("Enter amount: ");
            from.transfer(to, sc.nextDouble());
        } else {
            System.out.println("Account not found");
        }
    }

    static void applyInterest() {
        System.out.print("Enter account number: ");
        int accNo = sc.nextInt();

        BankAccount acc = findAccount(accNo);
        if (acc != null) {
            System.out.print("Enter interest rate: ");
            acc.applyInterest(sc.nextDouble());
        } else {
            System.out.println("Account not found");
        }
    }
}