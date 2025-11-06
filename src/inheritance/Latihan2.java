package inheritance;

//Account
class Account {
    String accNo;
    double balance;

    public Account(String accNo, double balance) {
        this.accNo = accNo;
        this.balance = balance;
    }

    public void showInfo() {
        System.out.println(accNo + " balance: " + balance);
    }
}

//SavingsAccount
class SavingsAccount extends Account {
    double interestRate;

    public SavingsAccount(String accNo, double balance, double interestRate) {
        super(accNo, balance);
        this.interestRate = interestRate;
    }

    void addInterest() {
        balance += balance * interestRate;
    }
}

//CheckingAccount
class CheckingAccount extends Account {
    double overdraftLimit;

    public CheckingAccount(String accNo, double balance, double overdraftLimit) {
        super(accNo, balance);
        this.overdraftLimit = overdraftLimit;
    }
}

//MainBank
public class Latihan2 {
    public static void main(String[] args) {
        Account[] accounts = {
            new SavingsAccount("SA001", 1000, 0.05),
            new CheckingAccount("CA001", 2000, 500),
            new SavingsAccount("SA002", 1500, 0.04)
        };

        for (Account acc : accounts) {
            if (acc instanceof SavingsAccount) {
                ((SavingsAccount) acc).addInterest(); // casting
            }
            acc.showInfo();
        }
    }
}
