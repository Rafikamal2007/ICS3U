package arrayIntro;

public class RafiArrayEven {
    public static void main(String[] args) {
        int[] num = new int[21];

        // Fill with random numbers between 10–99
        for (int i = 0; i < num.length; i++) {
            num[i] = (int)(Math.random() * 90 + 10);
            System.out.print(num[i] + " ");
        }

        System.out.println("\n");

        // Print only even numbers
        for (int i = 0; i < num.length; i++) {
            if (num[i] % 2 == 0)
                System.out.print(num[i] + " ");
        }
    }
}

