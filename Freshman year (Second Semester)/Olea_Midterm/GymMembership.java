package olea_midterm;

public class GymMembership {
    //  Attributes for superclass.
    protected String memberName;
    protected String memberShipType;
    protected int duration;
    
    protected boolean discount;
    
    //  Constructor for GymMembership:
    GymMembership(String newMemberName, String newMemberShipType,
                  int newDuration){
        this.memberName     = newMemberName;
        this.memberShipType = newMemberShipType;
        this.duration       = newDuration;
    }

    //  Superclass methods.
    protected boolean checkOffer(){
        return duration == 12;
    }
    
    //  Calculates the total fee based on what type of membership.
    protected double calculateFee(){
        if("Monthly".equals(this.memberShipType)){
            discount = false;
            return duration *= 50;
        }
        else if("Annual".equals(this.memberShipType)){
            discount = true;
            if(checkOffer()){
                double total = (duration * 100) * 0.9;
                return total += 200;
            }
            return duration *= 100;
        }
        return 0;
    }
    
    //  Checks if the membership is discounted.
    protected void ifDiscounted(){
        if(!discount){
            System.out.print("No special offers available.");
        }
    }
    
    public void printDetails(){
        System.out.println("Member Name: "     + this.memberName);
        System.out.println("Membership Type: " + this.memberShipType);
        System.out.println("Duration: "        + this.duration);
        System.out.println("Membership Fees: $" + calculateFee());
        System.out.print  ("Special Offers: " );   ifDiscounted();
        System.out.println("");
    }
}
