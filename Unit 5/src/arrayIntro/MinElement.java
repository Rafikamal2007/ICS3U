package arrayIntro;

public class RafiMinElement {
    public static void main(String[] args) {
        int[] ar = new int[18];

        // generate random numbers 10–20
        for (int i = 0; i < ar.length; i++) {
            ar[i] = (int) (Math.random() * 11 + 10);
            System.out.print(ar[i] + " ");
        }

        System.out.println("\n");

        int min = ar[0];
        int minIndex = 0;

        // find minimum value
        for (int i = 0; i < ar.length; i++) {
            if (ar[i] < min) {
                min = ar[i];
                minIndex = i;
            }
        }

        System.out.println("The minimum element is: " + min);
        System.out.print("The indexes of the minimum elements: ");

        // find all indexes with same minimum
        for (int i = 0; i < ar.length; i++) {
            if (ar[i] == min) {
                System.out.print(i + " ");
            }
        }
    }
}

