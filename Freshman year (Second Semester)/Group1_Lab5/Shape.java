package group1_lab5;

//  Parent class.
public class Shape {
    //  Parent attribute.
    public double PI = 3.141592265359;
    public double radius;
    public double height;
    
    //  Methods.
    public double getPerimeter(){
        return 0.0;
    }
            
    public double calculateArea(){
        return 0.0;
    }
    
    public void draw(){
        System.out.println("Drawing");
        getPerimeter();
        calculateArea();
    }
}
