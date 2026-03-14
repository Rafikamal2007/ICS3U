package stringsPart1;
import java.util.Scanner;

public class RafiLongestWord {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Enter a sentence:");
        String sentence = input.nextLine();

        longestWord(sentence);
    }

    public static void longestWord(String sentence) {

        String[] words = sentence.split(" ");

        String longest = words[0];

        for (int i = 1; i < words.length; i++) {
            if (words[i].length() > longest.length()) {
                longest = words[i];
            }
        }

        System.out.println(longest + " " + sentence.length());
    }
}

