package group1_lab4;

//  Main class.

import group1_lab5.Cylinder;
import group1_lab5.Circle;

public class Group1_Lab4 {
    
    //  Main method.
    public static void main(String[] args) {
        
        //  Operations for Circle.
        Circle circle = new Circle(3.0);
        circle.draw();
        
        //  Operations for Cylinder.
        Cylinder cylinder = new Cylinder(8.0, 5.0);
        cylinder.draw();
    }
}
