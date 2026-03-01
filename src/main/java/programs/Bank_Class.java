package programs;

public class Bank_Class {

    private double account_balance;


    public Bank_Class(double initial_balance) {
        if (initial_balance < 0) {
            System.out.println("Initial balance not Negative");
            this.account_balance = 0;
        } else {
            this.account_balance = initial_balance;
        }
    }

    public double getAccount_balance() {
        return account_balance;
    }

    public void deposit(double amount)
    {
if(amount>0)
{
    account_balance+=amount;
}
else {
    System.out.println("Deposit amount not be zero");
}
    }

    public void withdraw(double amount)
    {
if (account_balance>amount)
{
    account_balance-=amount;
}
else
{
    System.out.println("Amount is exces");
}
    }

}
