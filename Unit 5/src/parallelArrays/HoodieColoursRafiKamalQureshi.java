package parallelArrays;

public class HoodieColoursRafiKamalQureshi {
    public static void main(String[] args) {
        String[] colour = { "red", "orange", "yellow", "green", "blue", "purple", "white", "black" };
        int[] vote = { 6, 0, 1, 4, 6, 4, 2, 1 };

        int max = vote[0];
        for (int i = 0; i < vote.length; i++) {
            if (vote[i] > max) {
                max = vote[i];
            }
        }

        System.out.println("Winning colour/s:");
        for (int i = 0; i < vote.length; i++) {
            if (vote[i] == max) {
                System.out.print(colour[i] + " ");
            }
        }
        System.out.println("\n\nColour\t\tVotes");
        for (int i = 0; i < vote.length; i++) {
            System.out.println(colour[i] + "\t\t" + vote[i]);
        }
    }
}

