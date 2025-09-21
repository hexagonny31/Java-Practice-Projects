package olea_project;

import java.util.Scanner;

public class Admin extends User {
    private UserManager userManager;
    private CourseManager courseManager;
    
    // Constructor
    public Admin(String name, String password, String username, UserManager userManager, CourseManager courseManager) {
        super(name, password, username);
        this.userManager = userManager;
        this.courseManager = courseManager;
    }
    
    @Override
    public void viewDashboard() {
        int choice;
        do {
            System.out.println("[ ADMIN DASHBOARD ]");
            System.out.println("Name: " + name);
            System.out.println("Username: " + username);

            System.out.println("Viewing all users:");
            for (User user : userManager.getAllUsers()) {
                System.out.println("- " + user.getClass().getSimpleName() + ": " + user.name);
            }

            System.out.println("Viewing all courses:");
            for (Course course : courseManager.getAllCourses()) {
                System.out.println("- " + course.getTitle());
            }
       
            System.out.println("""
                               1 - Control Panel
                               2 - Log-out""");
            choice = scan.nextInt();
            scan.nextLine(); // consume leftover newline
            if (choice == 1) {
                controlPanel();
            }
        } while (choice != 2);
        System.out.println();
    }
    
    // Control Panel for Admin actions
    private void controlPanel() {
        int choice;
        do {
            System.out.println("\n[ ADMIN CONTROL PANEL ]");
            System.out.println("""
                               1 - Add User
                               2 - Delete User
                               3 - Go back""");
            choice = scan.nextInt();
            scan.nextLine();
            
            switch (choice) {
                case 1 -> System.out.println("Adding user...");   
                case 2 -> {
                    System.out.println("Deleting user...");
                    System.out.println("Viewing all users:");
                    for (User user : userManager.getAllUsers()) {
                        System.out.println("- " + user.getUsername() + ": " + user.name);
                    }
                    System.out.print("Enter username to delete: ");
                    String usernameToDelete = scan.nextLine();
                    userManager.deleteUser(usernameToDelete);
                } 
                case 3 -> System.out.println("Returning to dashboard...\n");  
                default -> System.out.println("Invalid choice. Try again.\n");
            }
        } while (choice != 3);
    }
}