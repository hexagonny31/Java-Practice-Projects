package group1_lab5;

public class Cylinder extends Shape {
    
    // Constructor for the sublcass, "Cylinder".
    public Cylinder(double radius, double height){
        this.radius = radius;
        this.height = height;
    }
    
    // Methods.
    @Override
    public void draw(){
        System.out.println("Drawing a cylinder with radius " + radius + " height " + height);
        System.out.println("Surface Area : " + getPerimeter());
        System.out.println("Volume : " + calculateArea());
    }
    
    @Override
    public double getPerimeter(){
        return 2 * PI * radius;
    }
    
    @Override
    public double calculateArea(){
        return (2 * PI * (radius * radius )) + (2 * PI * radius * height);
    }
}