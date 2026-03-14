package input;
import java.util.Scanner;

public class BonusCookies {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of cookies: ");
        int cookies = input.nextInt();

        int box = cookies / 12;
        int carton = box / 24;
        int boxLeftOver = box % 24;

        double cost = (carton * 24 * 1.14) + (boxLeftOver * 0.57);

        System.out.println("Number of boxes: " + box);
        System.out.println("Number of cartons: " + carton);
        System.out.println("Box Left Over: " + boxLeftOver);
        System.out.println("Cost: $" + cost);
    }
}
