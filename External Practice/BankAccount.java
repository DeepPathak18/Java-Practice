

        // Example of Strings are immutable in Java

public class BankAccount {
    String accountHolder;
    String accountNumber;

    BankAccount(String holder, String accNum) {
        accountHolder = holder;
        accountNumber = accNum;
    }

    void display() {
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Number: " + accountNumber);
    }

    public static void main(String[] args) {
        BankAccount acc1 = new BankAccount("Person1", "ACC123");
        BankAccount acc2 = new BankAccount(new String("Person2"), new String("ACC124"));

        acc1.display();
        acc2.display();
    }
}
