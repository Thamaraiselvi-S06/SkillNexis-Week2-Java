
class BankAccount
{
    int balance = 1000;

    void deposit(int amount)
    {
        balance = balance + amount;
        System.out.println("Deposited: " + amount);
        System.out.println("Current Balance: " + balance);
    }

    void withdraw(int amount)
    {
        if(amount <= balance)
        {
            balance = balance - amount;
            System.out.println("Withdrawn: " + amount);
            System.out.println("Current Balance: " + balance);
        }
        else
        {
            System.out.println("Insufficient Balance");
        }
    }
}

public class BankDemo
{
    public static void main(String args[])
    {
        BankAccount b1 = new BankAccount();

        System.out.println("Initial Balance: " + b1.balance);

        b1.deposit(500);

        b1.withdraw(200);
    }
}
