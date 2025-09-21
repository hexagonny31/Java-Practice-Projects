package olea_midterm;

public class PremiumMembership extends GymMembership {
    //  Special attributes for "PremiumMembership"
    private final boolean personalTrainerAvailable;
    private final boolean spaAccess;
    
    //  Constructor for subclass "GymMembership"
    PremiumMembership(String newMemberName, String newMemberShipType,
                      int newDuration,
                      boolean ifTrainerAvail, boolean ifSpaAccess){
        //  Call superclass constructor to avoid redundant code.
        super(newMemberName, newMemberShipType, newDuration);
        this.personalTrainerAvailable = ifTrainerAvail;
        this.spaAccess                = ifSpaAccess;
    }
    
    //  Checks if an offer is true else, false
    private String ifAvail(boolean offer){
        if(offer){
            return "Yes";
        }
        else{
            return "No";
        }
    }
    
    @Override
    protected void ifDiscounted(){
        if(!discount){
            System.out.print("No special offers available.");
        }
        System.out.print("10% discount on annual membership.");
    }
    
    @Override
    public void printDetails(){
        //  Call from the super for "printDetails()"
        super.printDetails();
        System.out.println("Personal Trainer Available: " + ifAvail(personalTrainerAvailable));
        System.out.println("Spa Access: "                 + ifAvail(spaAccess));
    }
}
