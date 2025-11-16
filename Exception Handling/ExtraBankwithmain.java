import java.util.Scanner;
class InvalidAmountException extends Exception {
    public InvalidAmountException(String message) {
        super(message);
    }
}
class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}

class BankApp {
    int accountNumber;
    String accountHolderName;
    double balance;

    BankApp(int accountNumber, String accountHolderName, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }

    void deposit(double amount) throws  InvalidAmountException   {
        if (amount <= 0) {
            throw new InvalidAmountException("Sarkhu Amount nathi aapyu.");
        }
        System.out.println("Depositing amount: " + amount);
        balance += amount;

    }

    void withdraw(double amount) throws InsufficientBalanceException, InvalidAmountException {
        if (amount <= 0) {
            throw new InvalidAmountException("Sarkhu Amount nathi aapyu..");
        }
        if (amount > balance) {
            throw new InsufficientBalanceException("aatla paise j nathi.");
        }
        System.out.println("Withdrawing amount: " + amount);
        balance -= amount;

    }
}

public class ExtraBankwithmain{
    public static void main(String[] args) {
        int opt;
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Account Number: ");
        int accNum = sc.nextInt();
        System.out.print("Enter Account Holder Name: ");
        String accHolderName = sc.next();
        System.out.println("Enter Initial Balance: ");
        double initialBalance = sc.nextDouble();
        BankApp account = new BankApp(accNum,accHolderName,initialBalance);
        System.out.println("1. Deposit\n2. Withdraw");
        System.out.print("Choose an option: ");
        opt = sc.nextInt();
        switch (opt) {
            case 1:
                try
                 {
                    System.out.print("Enter amount to deposit: ");
                    double depositAmount = sc.nextDouble();
                    account.deposit(depositAmount);
                    System.out.println("New Balance: " + account.balance);
                } catch (InvalidAmountException e) {
                    System.out.println(e.getMessage());
                }
                break;
            case 2:
                try
                {
                    System.out.print("Enter amount to Withdraw: ");
                    double withdrawAmount = sc.nextDouble();
                    account.withdraw(withdrawAmount);
                    System.out.println("New Balance: " + account.balance);
                } 
                catch (InsufficientBalanceException e) 
                {
                    System.out.println(e.getMessage());
                }
                catch(InvalidAmountException e)
                {
                    System.out.println(e.getMessage());
                }
                break;
            default:
                System.out.println("Invalid option selected.");
        }
        sc.close();
    }
}
