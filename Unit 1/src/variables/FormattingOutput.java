/*
 * Rafi
 * November 6, 2025
 * Formatting Output Example
 */

package variables;

public class FormattingOutput {
    public static void main(String[] args) {
        System.out.format("%-15s %10s %10s%n", "Team", "Wins", "Losses");
        System.out.format("%-15s %10d %10d%n", "Lions", 8, 2);
        System.out.format("%-15s %10d %10d%n", "Tigers", 6, 4);
        System.out.format("%-15s %10d %10d%n", "Bears", 7, 3);
        System.out.format("%-15s %10d %10d%n", "Wolves", 9, 1);
        System.out.format("%-15s %10d %10d%n", "Eagles", 5, 5);
        System.out.format("%-15s %10d %10d%n", "Falcons", 4, 6);
        System.out.format("%-15s %10d %10d%n", "Sharks", 3, 7);
    }
}