package ArrayReview;

public class RafiArrayReviewPart1 {
    public static void main(String[] args) {

        // Q1 - Method headers and example calls
        findDiagonal(5.0, 12.0);
        findDiagonal(3.5, 4.2);
        schedule(3, "Walmart");
        printOdds(3, 15);
        printOdds(10, 25);

        // Q2 - Find mistakes
        printName(1, 3, "Ben");
        // printName(2, 5.8, "Anna"); //  Error: 5.8 not int
        // printN("Ali", 5, 10);      //  Error: wrong order

        // Q3 - Array output
        int [] numbers = {5, 6, 3, 9, 10, 3, 6, 5, 7, 0, 11, 3};
        System.out.println(numbers[7] + "," + numbers.length);
        System.out.println(numbers[numbers[3]]);

        for (int i = 0; i < numbers.length; i++) {
            if (i == 2 || i == 4)
                System.out.print(numbers[i] + " ");
        }
        System.out.println();

        for (int j = 0; j < numbers.length; j++) {
            if (numbers[j] % 3 == 0)
                System.out.print(numbers[j] + " ");
        }
        System.out.println("*");

        // Q4 - Trace array
        int [] arr = new int[4];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = i + 1;
            System.out.print(arr[i] + ",");
        }
        System.out.println();

        // Q5 - Work with array k
        int[] k = new int[14];
        for (int i = 0; i < k.length; i++) {
            k[i] = (int)(Math.random() * 24) - 8; // -8 to 15
        }

        int sum = 0;
        for (int value : k) {
            sum += value;
        }
        double avg = (double) sum / k.length;
        System.out.println("Sum = " + sum);
        System.out.println("Average = " + avg);
        System.out.println("Lowest number: " + lowest(k));
        indexOfNegatives(k);

        // Q6 - Dice game
        int[] dice1 = new int[10];
        int[] dice2 = new int[10];

        for (int i = 0; i < 10; i++) {
            dice1[i] = (int)(Math.random() * 6) + 1;
            dice2[i] = (int)(Math.random() * 6) + 1;
        }

        printDiceOutcome(dice1);
        printDiceOutcome(dice2);
        System.out.println("Dice1 sixes: " + getNumOfSixes(dice1));
        System.out.println("Dice2 sixes: " + getNumOfSixes(dice2));
        printProduct(dice1, dice2);
    }

    // Methods
    public static double findDiagonal(double sideA, double sideB) {
        return Math.sqrt(sideA * sideA + sideB * sideB);
    }

    public static void schedule(int day, String storeName) {
        System.out.println("Day " + day + " - Work at " + storeName);
    }

    public static void printOdds(int numStart, int numStop) {
        for (int i = numStart; i <= numStop; i++) {
            if (i % 2 != 0)
                System.out.print(i + " ");
        }
        System.out.println();
    }

    public static void printName(int a, int b, String name) {
        for (int k = a; k <= b; k++)
            System.out.print(name + ", " + k);
        System.out.println();
    }

    public static int lowest(int[] k) {
        int min = k[0];
        for (int i = 1; i < k.length; i++) {
            if (k[i] < min)
                min = k[i];
        }
        return min;
    }

    public static void indexOfNegatives(int[] k) {
        for (int i = 0; i < k.length; i++) {
            if (k[i] < 0)
                System.out.println("Negative number at index: " + i);
        }
    }

    public static void printDiceOutcome(int[] dice) {
        for (int num : dice)
            System.out.print(num + " ");
        System.out.println();
    }

    public static int getNumOfSixes(int[] dice) {
        int count = 0;
        for (int num : dice) {
            if (num == 6)
                count++;
        }
        return count;
    }

    public static void printProduct(int[] dice1, int[] dice2) {
        for (int i = 0; i < dice1.length; i++) {
            int product = dice1[i] * dice2[i];
            if (dice1[i] == dice2[i] || product % 3 == 0)
                System.out.println("Round " + (i + 1) + ": Product = " + product);
        }
    }
}

