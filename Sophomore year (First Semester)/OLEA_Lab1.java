package olea_lab1;

public class OLEA_Lab1 {
    public static void main(String[] args) {
        int[] array = {10, 20, 22, 45, 525, 322, 700};
        
        System.out.print("Array -> {");
        for(int i = 0; i < array.length; i++) {
            System.out.print(array[i]);
            if(i + 1 < array.length) {
                System.out.print(", ");
            }
        }
        System.out.println("}\n");
        
        for(int i = 0; i < array.length; i++) {
            int tempElement = array[i] % 2;
            if(tempElement == 1) {
                System.out.println(array[i] + " is an odd number.");
            } else if(tempElement == 0) {
                System.out.println(array[i] + " is an even number.");
            }
        }
    }
}