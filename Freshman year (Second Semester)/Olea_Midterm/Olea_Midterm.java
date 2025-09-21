package olea_midterm;

public class Olea_Midterm {

    private static void main(String[] args) {
        //  New base membership.
        GymMembership base = new GymMembership("Njeri Inka", "Monthly", 6);
        System.out.println("Basic Membership Details:");
        base.printDetails();
        
        System.out.println("");
        
        PremiumMembership premium = new PremiumMembership("Willy Diantha", "Annual", 12, true, true);
        System.out.println("Premium Membership Details:");
        premium.printDetails();
    }
    
}
