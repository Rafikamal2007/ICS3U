package input;
import java.util.Scanner;

public class AverageMarkRafi {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter student name: ");
        String name = input.next();

        System.out.print("Enter first mark: ");
        double mark1 = input.nextDouble();

        System.out.print("Enter second mark: ");
        double mark2 = input.nextDouble();

        System.out.print("Enter third mark: ");
        double mark3 = input.nextDouble();

        double average = (mark1 + mark2 + mark3) / 3.0;

        System.out.println(name + "'s average mark is: " + average);
    }
}
