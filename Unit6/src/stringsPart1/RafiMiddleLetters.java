package stringsPart1;

import java.util.Scanner;

public class RafiMiddleLetters {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a word: ");
        String word = input.next();

        int len = word.length();
        int mid = len / 2;

        String result;

        if (len % 2 == 0) {
            // even → 2 middle letters
            result = word.substring(mid - 1, mid + 1);
        } else {
            // odd → 3 middle letters
            result = word.substring(mid - 1, mid + 2);
        }

        System.out.println(result);
    }
}
