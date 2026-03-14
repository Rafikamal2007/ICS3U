package twoDArrays;

public class ExampleTwoDArray {

    public static void main(String[] args) {

        int[][] array1 = new int[7][5];  // 7 rows, 5 columns

        for (int row = 0; row < 7; row++) {
            for (int col = 0; col < 5; col++) {
                array1[row][col] = (int)(Math.random() * 100 + 1);
                System.out.print(array1[row][col] + " ");
            }
            System.out.println();
        }
    }
}

