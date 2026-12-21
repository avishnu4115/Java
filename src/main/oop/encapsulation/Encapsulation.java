package main.oop.encapsulation;

/**
 * Encapsulation means keeping data and the methods that use it together,
 * while protecting the data from direct access. Here, BankAccount controls
 * changes to its balance through methods that check each amount.
 */
public class Encapsulation {

    public static void main(String[] args) {
        BankAccount account = new BankAccount("Vishnu");
        System.out.println(account.getOwner() + "'s starting balance: " + account.getBalance());

        account.deposit(100.0);
        account.withdraw(30.0);
        account.withdraw(1000.0); // Rejected because there is not enough money.
        account.deposit(-20.0); // Rejected because a deposit must be positive.

        System.out.println("Final balance: " + account.getBalance());
    }
}

/**
 * The fields are private, so code outside this class cannot change them
 * directly. Public methods provide controlled ways to read or update the data.
 */
class BankAccount {
    private final String owner;
    private double balance;

    BankAccount(String owner) {
        this.owner = owner;
    }

    public String getOwner() {
        return owner;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be positive.");
            return;
        }

        balance += amount;
        System.out.println("Deposit successful.");
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
            return;
        }
        if (amount > balance) {
            System.out.println("Withdrawal rejected: insufficient balance.");
            return;
        }

        balance -= amount;
        System.out.println("Withdrawal successful.");
    }
}