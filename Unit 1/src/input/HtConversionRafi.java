package input;
import java.util.Scanner;

public class HtConversionRafi {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = input.next();

        System.out.print("Enter your height in inches: ");
        double hinch = input.nextDouble();

        double hcm = hinch * 2.54;

        System.out.println("Hello, " + name + "! You are " + hcm + " cm tall.");
    }
}
