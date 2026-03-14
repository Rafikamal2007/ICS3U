
import java.util.Scanner;

public class RectanglePrintingRafi {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // First rectangle
        rectangle(6, 8); // Method call

        // Empty line
        System.out.println();

        // Ask user for two rectangles
        System.out.print("Enter length and width for first rectangle: ");
        int len1 = input.nextInt();
        int wid1 = input.nextInt();

        System.out.print("Enter length and width for second rectangle: ");
        int len2 = input.nextInt();
        int wid2 = input.nextInt();

        System.out.println();
        rectangle(len1, wid1); // First user rectangle
        System.out.println();
        rectangle(len2, wid2); // Second user rectangle

        input.close();
    }

    /**
     * Prints asterisks in a rectangle
     * pre: two integer parameters for length and width
     */
    public static void rectangle(int length, int width) {
        for (int i = 1; i <= length; i++) {
            for (int j = 1; j <= width; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
