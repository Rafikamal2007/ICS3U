package methodspractiseassignment;

import java.util.Scanner;

public class Time_Rafi {

	
	//Problem 1
			//scanner
			Scanner input = new Scanner(System.in);
			System.out.print("Enter the time in 24-hour format (0–24): ");
	       int timeInput = input.nextInt();
	       // validate input before calling method
	       while (timeInput < 0 || timeInput > 24) {
	           System.out.println("Input only numbers between 0 and 24:");
	           timeInput = input.nextInt();
	       }
	       // call method once input is valid
	       time(timeInput);
		
			
		//Problem 2
			// Ask for a three digit number!
			System.out.print("Enter a three digit number: ");
			int number = input.nextInt();
			
			// Check if a three digit number!;
			if (number > 999 || number < 100){
				System.out.print("NOT THREE DIGITS");
				//Not three digits
			}
			else
				digits(number);
			// Else then calculate
		//Problem 3
			//input
			System.out.print("Enter Number of Guests: ");
			int guests = input.nextInt();
			System.out.print("Enter Number of Guests per Table: ");
			int numPerTable = input.nextInt();
			input.close();
			//output
			System.out.print("You will need \u001B[1m"+tables(guests, numPerTable)+"\u001B[0m Tables \nfor \u001B[1m"+guests+"\u001B[0m Guests while having \u001B[1m"+numPerTable+"\u001B[0m Guests per Table");
		}
	//Method 1
		/**
		 * Method prints the given time in 12-hour format with AM/PM.
		 * Pre: an integer between 0 and 24 representing the hour in 24-hour format
		 * Post: prints the corresponding time in 12-hour notation,
		 *
		 */	 public static void time(int t) {
			
			 // Special cases for midnight and noon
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
	//Method 2
		
		 /**
		  * Displays the hundreds, tens, and ones digits of a three-digit number.
		  * Number must be a three-digit integer (100–999).
		  * post: prints the hundreds, tens, and ones digits to the console.
		  * Number the three-digit integer to be analyzed
		  */
		 public static void digits(int number) {
			 // remainder when divided by 10
			 int ones = number % 10;  
			 // remove ones, then take remainder
			 int tens = (number / 10) % 10; 
			 // integer division gives hundreds digit
			 int hundreds = number / 100;       
			 // print the digits values!
			 System.out.println("There is " + hundreds+" hundreds");
			 System.out.println("There is " + tens+" tens");
			 System.out.println("There is " + ones+" ones");
			
			 System.out.println();
		 }
	//Method 3
		 /**
		  * Calculates and returns the number of tables needed for an event.
		  * pre: two integer parameters — total number of guests and number of guests per table
		  * post: returns the minimum number of tables required to seat all guests
		  */
		 public static int tables(int guests, int numPerTable){
			 int cal = (guests + numPerTable - 1) / numPerTable;	//rounds up: adds (numPerTable - 1) to include extra guests	by rounding up the division.		// example: (10 guests + 4 - 1) /  4 = 13 / 4 = 3 tables
			 return cal;
		 }

}