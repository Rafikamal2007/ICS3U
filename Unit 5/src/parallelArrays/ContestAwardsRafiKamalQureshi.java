package parallelArrays;
import java.util.Random;

public class ContestAwardsRafiKamalQureshi {
    public static void main(String[] args) {
        String[] names = {"Ali", "Sara", "Ahmed", "Noor", "Hassan", "Fatima", "Bilal", "Ayesha", "Danish", "Laiba"};
        int[] scores = new int[10];
        String[] awards = new String[10];
        Random rand = new Random();

        for (int i = 0; i < scores.length; i++) {
            scores[i] = rand.nextInt(100);
            if (scores[i] > 85)
                awards[i] = "Gold Medal";
            else if (scores[i] >= 80)
                awards[i] = "Silver Medal";
            else if (scores[i] >= 75)
                awards[i] = "Bronze Medal";
            else
                awards[i] = "Participation";
        }

        System.out.println("Gold Medalists:");
        for (int i = 0; i < names.length; i++) {
            if (awards[i].equals("Gold Medal")) {
                System.out.println(names[i]);
            }
        }

        System.out.println("\nName\t\tScore\tAward");
        for (int i = 0; i < names.length; i++) {
            System.out.printf("%s\t\t%d\t%s%n", names[i], scores[i], awards[i]);
        }
    }
}


