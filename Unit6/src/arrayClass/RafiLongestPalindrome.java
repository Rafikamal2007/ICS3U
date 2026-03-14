package arrayClass;

import java.util.Scanner;

public class RafiLongestPalindrome {

    // part (a) – method checks if a word is palindrome
    public static boolean Palindrome(String word) {
        int left = 0;
        int right = word.length() - 1;

        while (left < right) {
            if (word.charAt(left) != word.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        // part (a)
        System.out.print("Enter one word: ");
        String word = in.nextLine();

        if (Palindrome(word)) {
            System.out.println(word + " is a palindrome.");
        } else {
            System.out.println(word + " is NOT a palindrome.");
        }

        // part (b)
        System.out.print("Enter a text (1–40 lowercase letters): ");
        String text = in.nextLine();

        int maxLen = 1;

        // check every possible substring
        for (int i = 0; i < text.length(); i++) {
            for (int j = i + 1; j <= text.length(); j++) {
                String sub = text.substring(i, j);

                if (Palindrome(sub) && sub.length() > maxLen) {
                    maxLen = sub.length();
                }
            }
        }

        System.out.println("Longest palindrome length: " + maxLen);

        in.close();
    }
}
