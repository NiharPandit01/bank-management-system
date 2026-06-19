package test;

public class BankAccount {

    protected String owner;
    protected double balance;
    protected int accNo;

    public BankAccount(String owner, double initialDeposit, int accNo) {
        this.owner = owner;
        this.balance = initialDeposit;
        this.accNo = accNo;
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited successfully. Balance: " + balance);
    }

    public boolean withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println("Withdraw successful. Balance: " + balance);
            return true;
        }
        System.out.println("Insufficient balance");
        return false;
    }

    public boolean transfer(BankAccount target, double amount) {
        if (balance >= amount) {
            this.balance -= amount;
            target.balance += amount;
            System.out.println("Transferred " + amount + " to " + target.owner);
            return true;
        }
        System.out.println("Transfer failed");
        return false;
    }

    public void checkBalance() {
        System.out.println("Balance: " + balance);
    }

    public void applyInterest(double rate) {
        if (balance < 1000) {
            System.out.println("Minimum balance not met");
            return;
        }
        double interest = balance * rate / 100;
        balance += interest;
        System.out.println("Interest added: " + interest);
    }

    @Override
    public String toString() {
        return accNo + " - " + owner + " - " + balance;
    }
}