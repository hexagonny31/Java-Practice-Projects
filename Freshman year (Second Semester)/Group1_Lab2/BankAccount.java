package group1_lab2;

public class BankAccount {
    //  Attributes:
    String accountHolder;
    String accountNumber;
    double balance;
    
    BankAccount(String accountHolder, String accountNumber, double balance) {
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance = balance;
        
        System.out.println("Account Created:");
    }
}
