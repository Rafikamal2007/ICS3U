
import java.util.Scanner;

public class RafiFrames {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a name: ");
        String name1 = input.nextLine();

        System.out.print("Enter a name: ");
        String name2 = input.nextLine();

        System.out.print("Enter a name: ");
        String name3 = input.nextLine();

        frameName(name1);
        System.out.println();
        frameName(name2);
        System.out.println();
        frameName(name3);

        input.close();
    }

    /* Purpose: print the name in star frames
     * pre: one String parameter for the name
     */
    public static void frameName(String name) {
        int length = name.length();
        for (int i = 0; i < length + 2; i++) {
            System.out.print("*");
        }
        System.out.println();
        System.out.println("*" + name + "*");
        for (int i = 0; i < length + 2; i++) {
            System.out.print("*");
        }
        System.out.println();
    }
}
