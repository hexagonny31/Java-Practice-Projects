package group1_lab2;
import java.util.Scanner;

public class Group1_Lab2 {
    
    static Scanner scanner = new Scanner(System.in);
    
    public static class BankAccount {
        //  Attributes:
        String accountHolder;
        String accountNumber;
        double balance;
        
        //  Constructor:
        BankAccount(String accountHolder, String accountNumber, double balance) {
            this.accountHolder = accountHolder;
            this.accountNumber = accountNumber;
            this.balance = balance;

            System.out.println("Account Created:");
        }
    }

    public static void main(String[] args) {
        
        //  Create a BankAccount object,
        System.out.print("Input account number: ");
        String inputNumber = scanner.nextLine();
        System.out.print("Input account holder name: ");
        String inputName = scanner.nextLine();
        System.out.println();
        
        BankAccount account = new BankAccount(inputName, inputNumber, 5000);
        double amount = 0;
        
        //  Display the account details.
        displayBalance(account.accountNumber, account.accountHolder, account.balance);
        System.out.println();
        
        //  Perform deposit and withdrawal operations.
        account.balance += deposit(amount);
        System.out.println("New Balance: $" + account.balance);
        System.out.println();
        account.balance -= withdraw(amount, account.balance);
        System.out.println("New Balance: $" + account.balance);
        System.out.println();
    }
    
    //  Bank operators.
    static double withdraw(double amount, double balance){
        System.out.print("Withdrawing: $");
        amount = scanner.nextDouble();

        if (amount > balance){
            System.out.println("Insuffisient Funds");
            return 0;
        }
        else if (amount < 0){
            System.out.println("Invalid amount");
            return 0;
        }
        else {
            return amount;
        }
    }
    static double deposit(double amount){
        System.out.print("Depositing: $");
        amount = scanner.nextDouble();

        if (amount < 0){
            System.out.println("Invalid amount");
            return 0;
        }
        else {
            return amount;
        }
    }
    static void displayBalance(String accountNumber, String accountHolder, double balance){
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Current Balance: $" + balance);
        System.out.println();
    }
    
}
