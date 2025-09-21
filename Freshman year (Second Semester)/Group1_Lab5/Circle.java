package group1_lab5;

//  Child class.
public class Circle extends Shape {
    private double radius;
    
    //  Constructor for circle object.
    public Circle(double radius){
        this.radius = radius;
    }

    //  Overrides the getPerimeter(), getArea(), and draw() methods.
    @Override
    public void draw(){
        System.out.println("Drawing a circle with radius " + radius);
        System.out.println("Perimeter : " + getPerimeter());
        System.out.println("Area : " + calculateArea());
    }
    
    @Override
    public double getPerimeter(){
        return 2 * PI * radius;
    }
    
    @Override
    public double calculateArea(){
        return PI * (radius * radius);
    }
}
