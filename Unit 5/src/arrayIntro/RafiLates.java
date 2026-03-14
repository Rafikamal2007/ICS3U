package arrayIntro;

public class RafiLates {
    public static void main(String[] args) {
        int[] lateStudent = new int[12];
        int sum = 0;

        // generate random numbers between 0–20
        for (int i = 0; i < lateStudent.length; i++) {
            lateStudent[i] = (int) (Math.random() * 21);
            System.out.print(lateStudent[i] + " ");
            sum += lateStudent[i];
        }

        double average = (double) sum / lateStudent.length;
        System.out.println("\nAverage number of lates: " + average);
    }
}
