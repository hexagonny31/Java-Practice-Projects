package olea_q2;

public class Building {
    //  Building Attributes.
    protected String address;
    /*  Using protected keyword so that the classes within the Building class
    can only use these attributes. */
    protected double area;
    protected double per_rent;
    protected int    floors;
    
    //  Constructor for Building class.
    public Building(String newAddress, double newArea, double newRent,
                    int newFloors)
    {
        this.address    = newAddress;
        this.area       = newArea;
        this.per_rent   = newRent;
        this.floors     = newFloors;
    }
    
    //  Parent methods.
    protected double calculateTotalRent()
    {
        return this.floors *= this.per_rent;
    }
    
    public void displayInfo()
    {
        System.out.println("Address: "          + this.address + ".");
        System.out.println("Number of floors: " + this.floors);
        System.out.println("Total Area: "       + this.area    + " sq meter");
    }
}
