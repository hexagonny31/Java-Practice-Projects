package olea_q2;

public class Commercial extends Building {
    private double office_space;
    
    //  Constructor specifically for Commercial Building class.
    public Commercial (String newAddress, double newArea, double newRent,
                       int newFloors, int newOfficeSpace)
    {
        super(newAddress, newArea, newRent, newFloors);
        this.office_space = newOfficeSpace;
    }
    
    @Override
    protected double calculateTotalRent()
    {
        return this.office_space *= this.per_rent;
    }
    
    @Override
    public void displayInfo()
    {
        System.out.println("Commercial Building Info:");
        super.displayInfo();
        System.out.println("Office Space: "          + this.office_space + " sq meter");
        System.out.println("Rent per Square Meter: " + this.per_rent     + " sq meter");
        System.out.println("Total Rent: $"           + calculateTotalRent());
    }
}
