package arrayIntro;
import java.util.Scanner;

public class SquaredIndex {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = input.nextInt();

        if (n <= 0) {
            System.out.println("No array is created.");
        } else {
            int[] array = new int[n];
            for (int i = 0; i < n; i++) {
                array[i] = i * i;
                System.out.print(array[i] + " ");
            }
        }
        input.close();
    }
}

