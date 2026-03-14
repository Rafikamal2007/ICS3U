package parallelArrays;
import java.util.Random;

public class RafiKamalQureshiQuizzes {
    public static void main(String[] args) {
        String[] names = {"Ali", "Sara", "Ahmed", "Noor", "Hassan", "Fatima", "Bilal", "Ayesha"};
        int[] quiz1 = new int[8];
        int[] quiz2 = new int[8];
        int[] quiz3 = new int[8];
        double[] average = new double[8];
        Random rand = new Random();

        for (int i = 0; i < names.length; i++) {
            quiz1[i] = rand.nextInt(66) + 35;
            quiz2[i] = rand.nextInt(66) + 35;
            quiz3[i] = rand.nextInt(66) + 35;
            average[i] = (quiz1[i] + quiz2[i] + quiz3[i]) / 3.0;
        }

        System.out.println("Name\tQuiz1\tQuiz2\tQuiz3\tAverage");
        for (int i = 0; i < names.length; i++) {
            System.out.printf("%s\t%d\t%d\t%d\t%.2f%n", names[i], quiz1[i], quiz2[i], quiz3[i], average[i]);
        }

        System.out.println("\nStudents with average >= 80:");
        for (int i = 0; i < names.length; i++) {
            if (average[i] >= 80) {
                System.out.println(names[i]);
            }
        }
    }
}

