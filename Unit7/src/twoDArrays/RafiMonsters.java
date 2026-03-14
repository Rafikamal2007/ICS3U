package twoDArrays;

import java.util.Scanner;

public class RafiMonsters {

    // Method to print a 2D array
    public static void arPrint(int[][] map) {
        for (int r = 0; r < map.length; r++) {
            for (int c = 0; c < map[0].length; c++) {
                System.out.print(map[r][c] + " ");
            }
            System.out.println();
        }
    }

    // Monster Fight Method
    public static int monsterFight() {
        int monster = (int)(Math.random() * 2 + 1); // 1–2
        int user = (int)(Math.random() * 5 + 1);     // 1–5

        System.out.println("Monster strength: " + monster);
        System.out.println("Your strength: " + user);

        if (user > monster)
            return 1;   // user wins
        else if (user < monster)
            return -1;  // user dies
        else
            return 0;   // tie
    }

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        int[][] map = new int[6][7];

        // ---- PLACE 5 MONSTERS ----
        int monstersPlaced = 0;
        while (monstersPlaced < 5) {
            int mr = (int)(Math.random() * 6);
            int mc = (int)(Math.random() * 7);

            if (map[mr][mc] == 0) {
                map[mr][mc] = 1; // monster = 1
                monstersPlaced++;
            }
        }

        // ---- PLACE 6 COINS (2–7) ----
        int coinsPlaced = 0;
        while (coinsPlaced < 6) {
            int cr = (int)(Math.random() * 6);
            int cc = (int)(Math.random() * 7);

            if (map[cr][cc] == 0) {
                map[cr][cc] = (int)(Math.random() * 6 + 2); // coins 2–7
                coinsPlaced++;
            }
        }

        System.out.println("Initial Map:");
        arPrint(map);

        int userCoins = 0;

        // ---- 5 ROUNDS ----
        for (int round = 1; round <= 5; round++) {

            System.out.println("\nRound " + round);
            System.out.print("Enter row (0–5): ");
            int ur = in.nextInt();

            System.out.print("Enter column (0–6): ");
            int uc = in.nextInt();

            if (map[ur][uc] >= 2) {
                // coins
                System.out.println("You got " + map[ur][uc] + " coins!");
                userCoins += map[ur][uc];
                map[ur][uc] = 0; // remove coins
            }
            else if (map[ur][uc] == 1) {
                // monster
                System.out.println("You found a monster!");

                int result = monsterFight();

                if (result == -1) {
                    System.out.println("You died.");
                    System.out.println("Game is over.");
                    return;
                }
                else if (result == 1) {
                    System.out.println("You won!");
                    map[ur][uc] = 0; // remove monster
                }
                else {
                    System.out.println("It's a tie!");
                }
            }
            else {
                System.out.println("Nothing there.");
            }

            System.out.println("Your total coins: " + userCoins);
        }

        System.out.println("\nGame is over.");
    }
}

