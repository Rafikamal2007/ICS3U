package RandomNumbers;

public class ReportCardRafi {
    public static void main(String[] args) {

        int mathMark = (int)(Math.random() * 11 + 90);       // 90-100
        int physicsMark = (int)(Math.random() * 18 + 60);    // 60-77
        int artMark = (int)(Math.random() * 26 + 75);        // 75-100
        int computerMark = (int)(Math.random() * 10 + 88);   // 88-97

        double average = (mathMark + physicsMark + artMark + computerMark) / 4.0;

        System.out.println("Math \t\t\t " + mathMark + "%");
        System.out.println("Physics \t\t " + physicsMark + "%");
        System.out.println("Art \t\t\t " + artMark + "%");
        System.out.println("Computer Studies \t " + computerMark + "%");
        System.out.println("-------------------------------");
        System.out.println("Average \t\t " + average + "%");
    }
}
