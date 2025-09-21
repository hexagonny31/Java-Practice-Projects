package olea_lab1a;
import java.util.Scanner;

public class Olea_Lab1a {

    public static void main(String[] args) {
        
        System.out.print("Enter number: ");
        Scanner myObj = new Scanner(System.in);
        int rows = myObj.nextInt();
        
        System.out.println();
        System.out.println("*");
        for (int i = 1; i <= rows; i++){
            pattern(i);
        }
        for (int i = rows - 1; i >= 1; i--){
            pattern(i);
        }
        System.out.println("*");
    }
    
    public static void pattern(int i){
        System.out.print("*");
            for (int j = 1; j <= i; j++){
                System.out.print(j);
            }
            for (int j = i - 1; j >= 1; j--){
                System.out.print(j);
            }
        System.out.println("*");
    }
}
