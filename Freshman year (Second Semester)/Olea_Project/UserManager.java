package olea_project;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.Iterator;
import java.util.List;

//  Dependency for adding users and deleting users for Admin class.
public class UserManager {
    private List<User> users = new ArrayList<>();

    public void addUser(User user) {
        users.add(user);
    }
    
    public void deleteUser(User user) {
        users.remove(user);
    }
    public void deleteUser(String username) {
    Iterator<User> iterator = users.iterator();
    while (iterator.hasNext()) {
        User user = iterator.next();
        if (user.getUsername().equals(username)) {
            iterator.remove();
            System.out.println(username + " has been deleted.");
            return;
        }
    }
    System.out.println("User not found.");
}

    public User login(String username, String password) {
        /*  For each user in users, if a user's username and password match the
        input values, print a success message indicating the user's role and
        return the matched user object.  */  
        for (User u : users) {
            if (u.getUsername().equals(username) && u.authenticate(password)) {
                String role = u.getClass().getSimpleName();
                System.out.println("Logging in as " + role + "...");
                return u;
            }
        }
        System.out.println("Incorrect username or password.\n");
        return null;
    }
    public User login() {
    Scanner scan = new Scanner(System.in);
    
    System.out.print("Enter your username: ");
    String username = scan.nextLine();

    System.out.print("Enter your password: ");
    String password = scan.nextLine();
    System.out.println("");

    for (User u : users) {
        if (u.getUsername().equals(username) && u.authenticate(password)) {
            String role = u.getClass().getSimpleName();
            System.out.println("Logging in as " + role + "...");
            System.out.println("");
            return u;
        }
    }
    System.out.println("Incorrect username or password.\n");
    return null;
}

    public List<User> getAllUsers() {
        return users;
    }
}
