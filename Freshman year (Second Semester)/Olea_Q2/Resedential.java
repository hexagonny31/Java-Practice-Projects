package olea_q2;

public class Resedential extends Building {
    //  Special attribute that this class can only use.
    private int apartments;
    
    //  Constructor pecifically for Resedential Building class.
    public Resedential (String newAddress, double newArea, double newRent,
                        int newFloors, int newApartments)
    {
        super(newAddress, newArea, newRent, newFloors);
        this.apartments = newApartments;
    }
    
    @Override
    protected double calculateTotalRent()
    {
        return this.apartments *= this.per_rent;
    }
    
    @Override
    public void displayInfo()
    {
        System.out.println("Resedential Building Info:");
        super.displayInfo();
        System.out.println("Number of Apartments: " + this.apartments);
        System.out.println("Rent per Apartment: "   + this.per_rent);
        System.out.println("Total Rent: $"          + calculateTotalRent());
    }
}