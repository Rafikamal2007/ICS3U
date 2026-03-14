package gameguesstheword;

import java.util.Scanner;
import java.util.Random;

public class GuessTheWord {

    public static String getRandomWord(String[] words) {
        Random rand = new Random();
        return words[rand.nextInt(words.length)];
    }

    public static boolean checkWin(String hiddenWord) {
        return !hiddenWord.contains("_");  
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Arrays of words for different difficulty levels
        String[] easyWords = {"apple", "mango", "bread", "grape", "peach",
                              "berry", "lemon", "olive", "toast", "candy"};

        String[] mediumWords = {"potato", "carrot", "tomato", "cheese", "cookie",
                                "butter", "onions", "pickle", "garlic", "noodle"};

        String[] hardWords = {"avocado", "broccoli", "spinach", "cucumber", "eggplant",
                              "zucchini", "pineapple", "mushroom", "cauliflower", "artichoke"};

        // Game introduction and difficulty selection
        System.out.println("--");
        System.out.println("GUESS THE WORD GAME");
        System.out.println("--");
        System.out.println("Computer will choose a word.");
        System.out.println();
        System.out.println("1. Snack Time (Easy)");
        System.out.println("2. Chef's Trial (Medium)");
        System.out.println("3. Final Bite (Hard)");
        System.out.print("Choose an event (1-3): ");

        int choice = input.nextInt();
        input.nextLine();

        String word = "";
        int attempts = 0;

        if (choice == 1) {
            word = getRandomWord(easyWords);
            attempts = 7;
            System.out.println("\nSnack Time selected.");
            System.out.println("You have 7 attempts.\n");

        } else if (choice == 2) {
            word = getRandomWord(mediumWords);
            attempts = 5;
            System.out.println("\nChef's Trial selected.");
            System.out.println("You have 5 attempts.\n");

        } else if (choice == 3) {
            word = getRandomWord(hardWords);
            attempts = 3;
            System.out.println("\nFinal Bite selected.");
            System.out.println("You have 3 attempts.\n");

        } else {  
            System.out.println("Invalid selection.");
            input.close();
            return;
        }

        // Initialize hidden word with underscores
        String hidden = "";
        for (int i = 0; i < word.length(); i++) {
            hidden += "_";
        }

        String guessed = "";  

        // Main game loop
        while (attempts > 0 && !checkWin(hidden)) {

            System.out.println("Word: " + hidden);
            System.out.println("Guessed letters: " + guessed);
            System.out.println("Attempts left: " + attempts);
            System.out.print("Enter a letter: ");

            char guess = input.next().toLowerCase().charAt(0);

            // Check if letter has already been guessed
            if (guessed.indexOf(guess) != -1) {
                System.out.println("Letter already guessed.\n");
                continue;
            }

            guessed += guess + " ";  

            boolean found = false;
            char[] temp = hidden.toCharArray();

            // Update hidden word if guess is correct
            for (int i = 0; i < word.length(); i++) {
                if (word.charAt(i) == guess) {
                    temp[i] = guess;
                    found = true;
                }
            }

            hidden = new String(temp);

            if (!found) {
                attempts--; 
                System.out.println("Wrong guess.\n");
            } else {
                System.out.println("Correct guess.\n");
            }
        }

        // End of game: win or lose
        if (checkWin(hidden)) {
            System.out.println("You guessed the word!");
            System.out.println("Word: " + word);
        } else {
            System.out.println("Game Over.");
            System.out.println("The word was: " + word);
        }

        input.close();
    }
}
