package methodpart2;
import java.util.Scanner;

public class RafiPerimeter {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int x1, y1, x2, y2, x3, y3;

        System.out.print("Enter x1 coordinate: ");
        x1 = input.nextInt();
        System.out.print("Enter y1 coordinate: ");
        y1 = input.nextInt();

        System.out.print("Enter x2 coordinate: ");
        x2 = input.nextInt();
        System.out.print("Enter y2 coordinate: ");
        y2 = input.nextInt();

        System.out.print("Enter x3 coordinate: ");
        x3 = input.nextInt();
        System.out.print("Enter y3 coordinate: ");
        y3 = input.nextInt();

        // Method calls to calculate side lengths
        double s1 = length(x1, y1, x2, y2);
        double s2 = length(x2, y2, x3, y3);
        double s3 = length(x1, y1, x3, y3);

        System.out.println("\ns1 = " + s1);
        System.out.println("s2 = " + s2);
        System.out.println("s3 = " + s3);

        // Call method to calculate perimeter
        double perimeter = trPerimeter(s1, s2, s3);

        if (perimeter == -1)
            System.out.println("\nTriangle does not exist.");
        else
            System.out.println("\nPerimeter = " + perimeter);

        input.close();
    }

    /**
     * purpose: calculate the length between two points (x1,y1) and (x2,y2)
     * pre: four integer parameters (x1, y1, x2, y2)
     * post: returns double length rounded to two decimals
     */
    public static double length(int x1, int y1, int x2, int y2) {
        double len = Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
        len = Math.round(len * 100) / 100.0; // round to 2 decimals
        return len;
    }

    /**
     * purpose: calculate the perimeter of a triangle given sides a,b,c
     * pre: three double parameters (a, b, c)
     * post: returns perimeter if valid triangle, else -1
     */
    public static double trPerimeter(double a, double b, double c) {
        if (a + b <= c || a + c <= b || b + c <= a)
            return -1;
        else {
            double p = a + b + c;
            p = Math.round(p * 100) / 100.0;
            return p;
        }
    }
}
