
class BankAccount {
    int accountNumber;
    String holderName;
    double balance;

    BankAccount(int number, String name, double balance) {
        this.accountNumber = number;
        this.holderName = name;
        this.balance = balance;
    }

    BankAccount(BankAccount b) {
        this.accountNumber = b.accountNumber;
        this.holderName = b.holderName;
        this.balance = b.balance;
    }
}

class SavingsAccount extends BankAccount {
    double interestRate;
    double minimumBalance;

    SavingsAccount(int number, String name, double balance,
                   double rate, double minimum) {
        super(number, name, balance);
        interestRate = rate;
        minimumBalance = minimum;
    }

    SavingsAccount(BankAccount b, double rate, double minimum) {
        super(b);
        interestRate = rate;
        minimumBalance = minimum;
    }

    void withdraw(double amount) {
        if (balance - amount >= minimumBalance) {
            balance -= amount;
            System.out.println("Withdrawal successful");
        } else {
            System.out.println("Withdrawal rejected");
        }
    }

    void creditInterest() {
        balance += balance * interestRate / 100;
    }

    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder: " + holderName);
        System.out.println("Balance: " + balance);
        System.out.println("Interest Rate: " + interestRate);
        System.out.println("Minimum Balance: " + minimumBalance);
    }
}

public class Q2 {
    public static void main(String[] args) {
        BankAccount b = new BankAccount(101, "John", 20000);

        SavingsAccount s = new SavingsAccount(b, 5, 5000);

        s.withdraw(5000);
        s.withdraw(12000);

        s.creditInterest();

        System.out.println("\nAccount Details:");
        s.display();
    }
}
