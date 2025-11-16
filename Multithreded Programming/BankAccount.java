class BankAccountBaseClass {
    private int balance;
    public BankAccountBaseClass(int balance) 
    {
        this.balance = balance;
    }
    public synchronized void withdraw(int amount) 
    {
        System.out.println(Thread.currentThread().getName() + " trying to withdraw " + amount);
        if (balance >= amount) 
        {
            balance -= amount;
            System.out.println(Thread.currentThread().getName() + " completed withdrawal. Now Balance is : " + balance);
        } 
        else 
        {
            System.out.println(Thread.currentThread().getName() + "Insufficient Balance");
        }
    }
    public synchronized void deposit(int amount) 
    {
        System.out.println(Thread.currentThread().getName() + " depositing " + amount);
        balance += amount;
        System.out.println(Thread.currentThread().getName() + " completed deposit.Now Balance is : " + balance);
    }
    public int getBalance() 
    {
        return balance;
    }
}

public class BankAccount {
    public static void main(String[] args) {
        BankAccountBaseClass account = new BankAccountBaseClass(1000);

        Thread t1 = new Thread(() -> account.withdraw(5000), "Thread-1");
        Thread t2 = new Thread(() -> account.deposit(2000), "Thread-2");
        t1.start();
        t2.start();
        try 
        {
            t1.join();
            t2.join();
        }
        catch (InterruptedException e) 
        {
            e.printStackTrace();
        }

        System.out.println("Final Balance: " + account.getBalance());
        System.out.println("24CE095- Deep Pathak");
    }
}