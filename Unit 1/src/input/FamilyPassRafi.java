package input;
import java.util.Scanner;

public class FamilyPassRafi {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of people: ");
        int NumPeople = input.nextInt();

        System.out.print("Enter number of rides: ");
        int rides = input.nextInt();

        double cost = 20 * NumPeople + 2 * rides;

        System.out.println("Total cost: $" + cost);
    }
}
