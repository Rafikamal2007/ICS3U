package methodspractiseassignment;

import java.util.Scanner;

/*
 * Program Name: MethodPractise_Dineh_Rafi_Sami.java
 * Purpose: Demonstrates three Java methods:
 *          1. Convert 24-hour time to 12-hour time
 *          2. Display hundreds, tens, and ones of a 3-digit number
 *          3. Calculate number of tables needed for an event
 * Authors: Dineh, Rafi, Sami
 * Date:27 October 2025
 */

public class MethodPractise_Dineh_Rafi_Sami {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // =======================
        // Problem 1: Time Conversion
        // =======================
        System.out.print("Enter the time in 24-hour format (0–24): ");
        int timeInput = input.nextInt();

        while (timeInput < 0 || timeInput > 24) {
            System.out.print("Invalid input. Enter a number between 0 and 24: ");
            timeInput = input.nextInt();
        }

        time(timeInput);  // call method to print 12-hour format

        // =======================
        // Problem 2: Three-Digit Number Digits
        // =======================
        System.out.print("Enter a three-digit number: ");
        int number = input.nextInt();

        while (number < 100 || number > 999) {
            System.out.print("NOT THREE DIGITS. Enter again: ");
            number = input.nextInt();
        }

        digits(number);  // call method to print hundreds, tens, ones

        // =======================
        // Problem 3: Tables for Guests
        // =======================
        System.out.print("Enter number of guests: ");
        int guests = input.nextInt();
        System.out.print("Enter number of guests per table: ");
        int numPerTable = input.nextInt();

        int totalTables = tables(guests, numPerTable);
        System.out.println("You will need " + totalTables + " table(s) for " + guests +
                " guests with " + numPerTable + " guests per table.");

        input.close();  // close scanner
    }

    // =======================
    // Method 1: Time Conversion
    // =======================
    public static void time(int t) {
        if (t == 0 || t == 24) {
            System.out.println("12 AM (midnight)");
        } else if (t == 12) {
            System.out.println("12 PM (noon)");
        } else if (t > 12) {
            System.out.println((t - 12) + " PM");
        } else {
            System.out.println(t + " AM");
        }
        System.out.println();
    }

    // =======================
    // Method 2: Three-Digit Number
    // =======================
    public static void digits(int number) {
        int ones = number % 10;
        int tens = (number / 10) % 10;
        int hundreds = number / 100;

        System.out.println("Hundreds: " + hundreds);
        System.out.println("Tens: " + tens);
        System.out.println("Ones: " + ones);
        System.out.println("hi sir how are you");
        System.out.println();
    }

    // =======================
    // Method 3: Tables Calculation
    // =======================
    public static int tables(int guests, int numPerTable) {
        return (guests + numPerTable - 1) / numPerTable;  // rounds up
    }
}