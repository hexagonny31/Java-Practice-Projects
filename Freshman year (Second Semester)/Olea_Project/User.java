package olea_project;

import java.util.Scanner;

public abstract class User {
    protected static final Scanner scan = new Scanner(System.in);
    
    // Attributes
    protected String name;
    protected String username;
    protected String password;
    
    // Constructors
    public User() {
        System.out.print("Enter your name: ");
        this.name = scan.nextLine();
        
        System.out.print("Enter your new username: ");
        this.username = scan.nextLine();
        
        System.out.print("Enter your new password: ");
        this.password = scan.nextLine();
        System.out.println("");
    }
    
    public User(String name, String password, String username) {
        this.name = name;
        this.password = password;
        this.username = username;
    }

    // Getter
    public String getUsername() {
        return username;
    }
    
    // Abstract method
    public abstract void viewDashboard();
    
    // Authenticate user
    public boolean authenticate(String password) {
        return this.password.equals(password);
    }
}