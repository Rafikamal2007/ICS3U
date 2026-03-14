package arrayClass;

import java.util.Arrays;
import java.util.Scanner;
import java.util.Random;

public class RafiArrayMethods2 {

    public static void main(String[] args) {

        int[] ar = new int[20];
        Random rand = new Random();

        // fill with random numbers 10–99
        for (int i = 0; i < ar.length; i++) {
            ar[i] = rand.nextInt(90) + 10; // 10–99
        }

        // print original
        System.out.println("Original Array: " + Arrays.toString(ar));

        // sort
        Arrays.sort(ar);

        // print sorted
        System.out.println("Sorted Array:   " + Arrays.toString(ar));

        // ask user to search a number
        Scanner in = new Scanner(System.in);
        System.out.print("Enter a number to search: ");
        int value = in.nextInt();

        int index = Arrays.binarySearch(ar, value);

        if (index >= 0) {
            System.out.println(value + " found at index " + index);
        } else {
            System.out.println(value + " not found in the array.");
        }

        in.close();
    }
}

