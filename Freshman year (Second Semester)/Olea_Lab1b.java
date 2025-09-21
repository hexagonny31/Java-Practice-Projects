package olea_lab1b;
import java.util.Scanner;

public class Olea_Lab1b {

    public static void main(String[] args) {
        
        System.out.print("Enter number: ");
        Scanner myObj = new Scanner(System.in);
        int rows = myObj.nextInt();
        
        if (rows % 2 == 0) {
            rows++;
            System.out.println("""
                               The number you entered is even.
                               Adding another row to make it symmetric.""");
        }
        
        System.out.println();
        for (int i = 0; i < rows; i++){
            for (int j = 0; j < rows; j++){
                if (i == j || i + j == rows - 1){
                    System.out.print("*");
                }
                else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}