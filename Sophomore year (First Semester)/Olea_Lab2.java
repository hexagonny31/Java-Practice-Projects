package olea_lab2;
import java.util.Scanner;

public class Olea_Lab2 {
    public static void bubbleSort(int[] array) {
        //  the position of the array.
        for (int i = 0; i < array.length - 1; ++i) {
            //  the inner loop for comparing the elements.
            for (int j = 0; j < array.length - i - 1; ++j) {
                //  if the current element is greater than the next element, then swap.
                if (array[j] > array[j + 1]) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
            }
        }
    }

    public static void selectionSort(int[] array) {
        for (int i = 0; i < array.length - 1; ++i) {
            int highestIndex = i;
            //  finding the highest element.
            for (int j = i + 1; j < array.length; ++j) {
                if (array[j] > array[highestIndex]) highestIndex = j;
            }
            //  if the highest element is the same as the current index, then swap.
            if (highestIndex != i) {
                int temp = array[i];
                array[i] = array[highestIndex];
                array[highestIndex] = temp;
            }
        }
    }

    public static void print(int[] array) {
        for (int i = 0; i < array.length; ++i) {
            System.out.print(array[i]);
            if (i + 1 < array.length) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }

    public static int sumArray(int[] array, String type) {
        int sum = 0;
        //  finding the remainder of the current element and sums up if the it matches to an odd or even number.
        if (type.equals("even")) {
            for (int value : array) {
                if (value % 2 == 0) sum += value;
            }
        } else if (type.equals("odd")) {
            for (int value : array) {
                if (value % 2 == 1) sum += value;
            }
        }
        return sum;
    }

    public static int findElement(int[] array, String type) {
        int tempIndex = 0;
        //  finding the highest or lowest number by comparing the current index to a temporary index.
        for (int i = 0; i < array.length; i++) {
            if (type.equals("max")) {
                if (array[i] > array[tempIndex]) tempIndex = i;
            } else if (type.equals("min")) {
                if (array[i] < array[tempIndex]) tempIndex = i;
            }
        }
        return array[tempIndex];
    }

    public static void main(String[] args) {
        final int maxSize = 10;
        int[] powerLevels = new int[maxSize];
        Scanner scanner = new Scanner(System.in);

        for (int i = 0; i < maxSize; i++) {
            String ordinal;
            ordinal = switch (i) {
                case 0 -> "st";
                case 1 -> "nd";
                case 2 -> "rd";
                default -> "th";
            };

            System.out.print("Enter your " + (i + 1) + ordinal + " element: ");
            powerLevels[i] = scanner.nextInt();
        }

        System.out.println("\nOriginal array:");
        print(powerLevels);

        System.out.println("\nBubble Sort (Ascending):");
        bubbleSort(powerLevels);
        print(powerLevels);

        System.out.println("Selection Sort (Descending):");
        selectionSort(powerLevels);
        print(powerLevels);

        System.out.println("\nAnalysis:");
        System.out.println("Sum of odd numbers: "  + sumArray(powerLevels, "odd"));
        System.out.println("Sum of even numbers: " + sumArray(powerLevels, "even"));
        System.out.println("Minimum Power Level: " + findElement(powerLevels, "min"));
        System.out.println("Maximum Power Level: " + findElement(powerLevels, "max"));

        scanner.close();
    }
}
