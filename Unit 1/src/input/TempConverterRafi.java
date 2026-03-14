package input;
import java.util.Scanner;

public class TempConverterRafi {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter temperature in Celsius: ");
        double C = input.nextDouble();

        double F = (C * 9 / 5) + 32;

        System.out.println("Temperature in Fahrenheit: " + F);
    }
}
