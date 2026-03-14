package arrayIntro;

public class RafiArrayOutput {
    public static void main(String[] args) {
        int[] arr = new int[15];

        // fill array with random values from -10 to 20
        for (int i = 0; i < arr.length; i++) {
            arr[i] = (int) (Math.random() * 31 - 10);
            System.out.print(arr[i] + " ");
        }

        System.out.println("\n");

        // print reverse order
        for (int i = arr.length - 1; i >= 0; i--) {
            System.out.print(arr[i] + " ");
        }

        System.out.println("\n");

        // print 5 elements per line
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
            if ((i + 1) % 5 == 0) {
                System.out.println();
            }
        }
    }
}

