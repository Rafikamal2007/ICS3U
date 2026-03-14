package  RandomNumbers;

public class RollingDiceRafi {
    public static void main(String[] args) {

        int dice1 = (int)(Math.random() * 6 + 1); // random 1-6
        int dice2 = (int)(Math.random() * 6 + 1); // random 1-6
        int sum = dice1 + dice2;                  // sum of dice

        System.out.println("The value of the first die is " + dice1 + ".");
        System.out.println("The value of the second die is " + dice2 + ".");
        System.out.println("The sum of the two dice is " + sum + ".");
    }
}

