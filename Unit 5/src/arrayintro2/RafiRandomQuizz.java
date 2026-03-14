package arrayintro2;  // replace with your package name

import java.util.Random;

public class RafiRandomQuizz {
    public static void main(String[] args) {
        // Step 1: Create array for question numbers 1 to 15
        int[] num = new int[15];
        for (int i = 0; i < 15; i++) {
            num[i] = i + 1;
        }

        // Step 2: Shuffle the numbers in num array
        Random rand = new Random();
        for (int i = 0; i < num.length; i++) {
            int r = rand.nextInt(num.length);
            int temp = num[i];
            num[i] = num[r];
            num[r] = temp;
        }

        // Step 3: Create the question array
        String[] Q = {
            "What is the capital of France?",
            "Which fruit grows in bunches?",
            "Who wrote Romeo and Juliet?",
            "Which planet is the largest in our solar system?",
            "What is the boiling point of water in Celsius?",
            "Which element has the symbol O?",
            "What is 5 + 7?",
            "Which continent is Egypt in?",
            "Which animal is known as the king of the jungle?",
            "What is the square root of 81?",
            "Which gas do humans breathe in for life?",
            "Which fruit is yellow and sour?",
            "Which ocean is the largest?",
            "Who painted the Mona Lisa?",
            "Which sport uses a shuttlecock?"
        };

        // Step 4: Print the random question order
        System.out.println("Random question order (indices):");
        for (int i = 0; i < num.length; i++) {
            System.out.print(num[i] + " ");
        }
        System.out.println("\n");

        // Step 5: Print questions in random order
        System.out.println("Questions in random order:");
        for (int i = 0; i < num.length; i++) {
            int index = num[i] - 1; // adjust because array index starts at 0
            System.out.println("Question " + num[i] + ": " + Q[index]);
        }
    }
}

