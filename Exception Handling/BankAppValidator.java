import java.util.Scanner;

class BankApp {
    int accountNumber;
    String accountHolderName;
    double balance;

    BankApp(int accountNumber, String accountHolderName, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }

    void deposit(double amount) throws Exception {
        if (amount <= 0) {
            throw new Exception("Deposit amount to be positive.");
        }
        System.out.println("Depositing amount: " + amount);
        balance += amount;

    }

    void withdraw(double amount) throws Exception {
        if (amount <= 0) {
            throw new Exception("Withdraw amount to be positive.");
        }
        if (amount > balance) {
            throw new Exception("Insufficient balance.");
        }
        System.out.println("Withdrawing amount: " + amount);
        balance -= amount;

    }
}

public class BankAppValidator {
    public static void main(String[] args) {
        int opt;
       
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Account Number: ");
        int accNum = sc.nextInt();
        System.out.print("Enter Account Holder Name: ");
        String accHolderName = sc.next();
        System.out.println("Enter Intial Balance");
        int balance = sc.nextInt();
         BankApp account = new BankApp(accNum,accHolderName,balance );
        System.out.println("1. Deposit\n2. Withdraw");
        System.out.print("Choose an option: ");
        opt = sc.nextInt();
        switch (opt) {
            case 1:
                try {
                    System.out.print("Enter amount to deposit: ");
                    double depositAmount = sc.nextDouble();
                    account.deposit(depositAmount);
                    System.out.println("New Balance: " + account.balance);
                } catch (Exception e) {
                    System.out.println(e);
                }
                break;
            case 2:
                try {
                    System.out.print("Enter amount to Withdraw: ");
                    double withdrawAmount = sc.nextDouble();
                    account.withdraw(withdrawAmount);
                    System.out.println("New Balance: " + account.balance);
                } catch (Exception e) {
                    System.out.println(e);
                }
                break;
            default:
                System.out.println("Invalid option selected.");
        }
        sc.close();
        System.out.println("24CE095- Deep Pathak");
    }
}
