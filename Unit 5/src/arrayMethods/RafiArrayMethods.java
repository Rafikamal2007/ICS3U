package arrayMethods;
import java.util.Scanner;

public class RafiArrayMethods {

    // a) ArRandom – fills an array with random integers between start and end
    // pre: array, start, and end are given
    // post: fills array with random integers between start and end
    public static void ArRandom(int[] ar, int start, int end) {
        if (start > end) {
            int temp = start;
            start = end;
            end = temp;
        }
        for (int i = 0; i < ar.length; i++) {
            ar[i] = (int) (Math.random() * (end - start + 1)) + start;
        }
    }

    // b) ArPrint – prints array in one row
    // pre: array is given
    // post: prints array elements
    public static void ArPrint(int[] ar) {
        for (int i = 0; i < ar.length; i++) {
            System.out.print(ar[i] + " ");
        }
        System.out.println();
    }

    // c) ArMax – returns maximum element from array
    // pre: array is given
    // post: returns the max value
    public static int ArMax(int[] ar) {
        int max = ar[0];
        for (int i = 1; i < ar.length; i++) {
            if (ar[i] > max)
                max = ar[i];
        }
        return max;
    }

    // d) ArReverse – reverses all elements in an array
    // pre: array is given
    // post: reverses the array
    public static void ArReverse(int[] ar) {
        for (int i = 0; i < ar.length / 2; i++) {
            int temp = ar[i];
            ar[i] = ar[ar.length - 1 - i];
            ar[ar.length - 1 - i] = temp;
        }
    }

    // e) ArSearch – checks if a number exists in the array and prints its index
    // pre: array and number are given
    // post: prints result if number found or not
    public static void ArSearch(int[] ar, int number) {
        boolean found = false;
        for (int i = 0; i < ar.length; i++) {
            if (ar[i] == number) {
                System.out.println("Number " + number + " found at index " + i);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Number " + number + " not found in array.");
        }
    }

    // f) ArTotal – returns sum of all elements in the array
    // pre: array is given
    // post: returns total sum
    public static int ArTotal(int[] ar) {
        int sum = 0;
        for (int i = 0; i < ar.length; i++) {
            sum += ar[i];
        }
        return sum;
    }

    // MAIN METHOD
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter start number: ");
        int start = input.nextInt();
        System.out.print("Enter end number: ");
        int end = input.nextInt();

        int[] myArray = new int[10]; // array with 10 elements

        // Call ArRandom to fill array
        ArRandom(myArray, start, end);

        System.out.println("Initial Array:");
        ArPrint(myArray);

        // Output max value
        System.out.println("Maximum element: " + ArMax(myArray));

        // Output total
        System.out.println("Sum of all elements: " + ArTotal(myArray));

        // Reverse and print again
        ArReverse(myArray);
        System.out.println("Reversed Array:");
        ArPrint(myArray);

        // Search a number
        System.out.print("Enter a number to search in the array: ");
        int number = input.nextInt();
        ArSearch(myArray, number);
    }
}