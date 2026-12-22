
class Account {

    int accountNo;
    double balance;

    Account(int accountNo, double balance) {
        this.accountNo = accountNo;
        this.balance = balance;
    }

    void transfer(double amount, Account to) {
        transfer(amount, to, "Normal transfer", false);
    }

    void transfer(double amount, Account to, String remark) {
        transfer(amount, to, remark, false);
    }

    void transfer(double amount, Account to, boolean notifyBySms) {
        transfer(amount, to, "Bank transfer", notifyBySms);
    }

    void transfer(Account to, double amount) {
        transfer(amount, to, "Reversed parameter order", false);
    }

    void transfer(double amount, Account to,
                  String remark, boolean notifyBySms) {

        if (amount <= 0 || balance < amount) {
            System.out.println("Insufficient balance or invalid amount");
            return;
        }

        balance -= amount;
        to.balance += amount;

        System.out.println(remark);
        System.out.println("Transferred: " + amount);

        if (notifyBySms)
            System.out.println("SMS notification sent");

        System.out.println("Transaction successful");
    }

    public static void main(String[] args) {

        Account a1 = new Account(101, 10000);
        Account a2 = new Account(102, 5000);

        a1.transfer(100, a2);
        a1.transfer(200, a2, "Payment");
        a1.transfer(300, a2, true);
        a1.transfer(a2, 400);

        System.out.println("Account 1: " + a1.balance);
        System.out.println("Account 2: " + a2.balance);
    }
}

/*
transfer(100, acc) and transfer(acc, 100) call
different overloads because their parameter order differs.

Having both signatures may confuse developers.
A consistent API parameter order is better.
*/
