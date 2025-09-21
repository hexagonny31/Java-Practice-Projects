package olea_q2;

/*
    Write a Java program to create a class called "Building" with attributes for address,
number of floors, and total area.

    Create subclasses "ResidentialBuilding" and "CommercialBuilding" that add specific
attributes like number of apartments for residential and office space for commercial buildings.

    Implement a method to calculate the total rent for each subclass.
*/

public class Olea_Q2 {

    public static void main(String[] args) {
        
        //  New building object.
        Resedential rb = new Resedential("99 ABC Street",2500, 1000, 10, 20);
        //  Information for Building classes.
        rb.displayInfo();
        
        System.out.println("");
        
        Commercial cb = new Commercial("00 PQR Business Avenue", 4500, 20, 15, 3000);
        cb.displayInfo();
    }  
}
