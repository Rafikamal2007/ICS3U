package stringsPart1;
import java.util.Scanner;

public class RafiAlphabetical3 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a word: ");
        String w1 = input.next();

        System.out.print("Enter a second word: ");
        String w2 = input.next();

        System.out.print("Enter a third word: ");
        String w3 = input.next();

        String first = w1;
        String second = w2;
        String third = w3;

        // Compare and sort manually
        if (first.compareTo(second) > 0) {
            String temp = first;
            first = second;
            second = temp;
        }

        if (second.compareTo(third) > 0) {
            String temp = second;
            second = third;
            third = temp;
        }

        if (first.compareTo(second) > 0) {
            String temp = first;
            first = second;
            second = temp;
        }

        System.out.println(first + " " + second + " " + third);
    }
}

