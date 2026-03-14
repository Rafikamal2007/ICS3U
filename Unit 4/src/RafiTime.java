
import java.util.Scanner;

public class RafiTime {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a time: ");
        int time1 = input.nextInt();

        System.out.print("Enter a time: ");
        int time2 = input.nextInt();

        System.out.print("Enter a time: ");
        int time3 = input.nextInt();

        System.out.print("Enter a time: ");
        int time4 = input.nextInt();

        timeConvertor(time1);
        timeConvertor(time2);
        timeConvertor(time3);
        timeConvertor(time4);

        input.close();
    }

    /** Convert minutes to hours and minutes, print the result
     * pre: one integer parameter time
     */
    public static void timeConvertor(int time) {
        int hours = time / 60;
        int minutes = time % 60;

        // Format minutes to two digits (e.g., 1:05)
        System.out.printf("%d:%02d%n", hours, minutes);
    }
}
