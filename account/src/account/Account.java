package account;

public class Account {

    private double balance;

    public Account(int pin)
        balance = 0;

    public double checkBalance() {

        return balance;
    }


    public void deposit(double amount) {
        if(amount > 0 )
            balance += amount;
    }

    public void withdraw(double amount) {
        if(amount > 0 && balance > amount)
            balance -= amount;
    }
}


