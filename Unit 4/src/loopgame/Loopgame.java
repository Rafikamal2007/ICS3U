package loopgame;

import java.util.Scanner;


public class Loopgame {

	public static void main(String[] args) {
		//varibles

		int pointsUser = 0;

		int pointsCpu = 0;



		int roundsWonUser = 0;

		int roundsWonCpu = 0;



		int ties = 0;

		int twoLosers = 0;



		int streakUser = 0;

		int streakCpu = 0;



		int bonusUsedUser = 0;

		int bonusUsedCpu = 0;



		printRules(); // show rules once



		Scanner in = new Scanner(System.in);



		// play exactly 10 rounds

		for (int round = 1; round <= 10; round++) {

		System.out.println();

		printlnAnimated("====== round " + round + " ======");



		// read user's guess; only even/odd is accepted

		String userGuess = readGuess(in);



		// cpu guess is simple and based on your guess + round number

		String cpuGuess = cpuGuessForRound(userGuess, round);



		// dice are now random

		int d1 = die1ForRound(); // random 1–6

		int d2 = die2ForRound(); // random 1–6

		int sum = d1 + d2;



		// check if sum is even or odd

		String p = parity(sum);



		// who guessed right this round

		boolean userCorrect = userGuess.equals(p);

		boolean cpuCorrect = cpuGuess.equals(p);



		// show guesses and dice result

		printlnAnimated("you guessed: " + userGuess.toUpperCase() + " | cpu guessed: " + cpuGuess.toUpperCase());

		printlnAnimated("dice rolled:");



		// show first die

		showDie(d1);



		// centered plus sign between dice

		printlnAnimated(" +");



		// show second die

		showDie(d2);



		// show total after both dice

		printlnAnimated("total = " + sum + " → " + p.toUpperCase());



		// about the outcome

		if (userCorrect && cpuCorrect) {

		printlnAnimated(tieMsg(round));

		} else if (userCorrect) {

		printlnAnimated(winMsg("You", round));

		printlnAnimated(loseMsg("CPU", round));

		} else if (cpuCorrect) {

		printlnAnimated(winMsg("CPU", round));

		printlnAnimated(loseMsg("You", round));

		} else {

		printlnAnimated("both wrong. no points this round.");

		}



		// scoring rules for the round

		if (userCorrect && cpuCorrect) {

		pointsUser += 1;

		pointsCpu += 1;

		ties++;

		} else if (userCorrect) {

		pointsUser += 2;

		roundsWonUser++;

		} else if (cpuCorrect) {

		pointsCpu += 2;

		roundsWonCpu++;

		} else {

		twoLosers++;

		}



		// update streaks and check for a +2 bonus (max 2 times each)

		streakUser = updateStreak(streakUser, userCorrect);

		if (streakUser == 3 && bonusUsedUser < 2) {

		pointsUser += 2;

		bonusUsedUser++;

		streakUser = 0;

		printlnAnimated("bonus! you hit 3 in a row → +2 (bonus " + bonusUsedUser + "/2).");

		}



		streakCpu = updateStreak(streakCpu, cpuCorrect);

		if (streakCpu == 3 && bonusUsedCpu < 2) {

		pointsCpu += 2;

		bonusUsedCpu++;

		streakCpu = 0;

		printlnAnimated("bonus! cpu hit 3 in a row → +2 (bonus " + bonusUsedCpu + "/2).");

		}



		// show running totals after this round

		printlnAnimated("round " + round + " score → you: " + pointsUser + " | cpu: " + pointsCpu);

		}



		// final report

		System.out.println();

		printlnAnimated("===== final results =====");

		printlnAnimated("you: " + pointsUser + " pts | cpu: " + pointsCpu + " pts");

		printlnAnimated("rounds won — you: " + roundsWonUser + " | cpu: " + roundsWonCpu);

		printlnAnimated("ties: " + ties + " | two-losers rounds: " + twoLosers);

		printlnAnimated("bonuses used — you: " + bonusUsedUser + "/2 | cpu: " + bonusUsedCpu + "/2");



		// final winner line

		if (pointsUser > pointsCpu) {

		printlnAnimated("you win the game!");

		} else if (pointsUser < pointsCpu) {

		printlnAnimated("cpu wins the game!");

		} else {

		printlnAnimated("it's an overall tie!");

		}

		}



		// method 1

		/**

		* prints the rules of the game

		* pre: none

		* post: rules text is printed to the console

		*/

		public static void printRules() {

		// simple explanation for the player using animated lines

		printlnAnimated("=== dice even/odd — 10 rounds ===");

		printlnAnimated("two dice are rolled. you and the computer guess even or odd for the sum.");

		printlnAnimated("sole correct: +2 | both correct: +1 each | both wrong: +0.");

		printlnAnimated("bonus: 3 correct in a row → +2 (max 2 per player).");

		}



		// method 2

		/**

		* reads and normalizes the user's guess to "even" or "odd"

		* pre: scanner connected to system.in

		* post: returns "even" or "odd"; keeps asking until valid

		*/

		public static String readGuess(Scanner in) {

		// loop until a correct input is typed

		while (true) {

		printlnAnimated("your guess (even/odd): ");

		String s = in.nextLine().trim().toLowerCase(); // make input clean

		if (s.equals("e")) s = "even"; // allow short forms

		if (s.equals("o")) s = "odd";

		// if valid, return it

		if (s.equals("even") || s.equals("odd")) return s;

		// otherwise ask again

		printlnAnimated("please type 'even' or 'odd' (or 'e'/'o').");

		}

		}



		// method 3

		/**

		* returns if a number is even or odd

		* pre: any integer

		* post: returns "even" if divisible by 2, otherwise "odd"

		*/

		public static String parity(int value) {

		// check remainder when dividing by 2

		if (value % 2 == 0) {

		return "even"; // even number

		} else {

		return "odd"; // odd number

		}

		}



		// method 4

		/**

		* decides cpu guess using a simple pattern

		* pre: userGuess is "even" or "odd"; round >= 1

		* post: odd rounds = opposite of user, even rounds = same as user

		*/

		public static String cpuGuessForRound(String userGuess, int round) {

		// cpu picks opposite on odd rounds, same on even rounds

		boolean oddRound = (round % 2 == 1);

		if (oddRound) {

		if (userGuess.equals("even")) return "odd";

		else return "even";

		} else {

		return userGuess;

		}

		}



		// method 5

		/**

		* gets a random number from 1 to 6 for the first die

		* pre: none

		* post: returns a random value between 1 and 6

		*/

		public static int die1ForRound() {

		// random number 1 to 6 for first die

		int roll = (int)(Math.random() * 6) + 1;

		return roll;

		}



		// method 6

		/**

		* gets a random number from 1 to 6 for the second die

		* pre: none

		* post: returns a random value between 1 and 6

		*/

		public static int die2ForRound() {

		// random number 1 to 6 for second die

		int roll = (int)(Math.random() * 6) + 1;

		return roll;

		}



		// method 7

		/**

		* updates the streak counter for 3-in-a-row bonus

		* pre: current >= 0; correctThisRound true if guessed right

		* post: returns updated streak (adds 1 or resets to 0)

		*/

		public static int updateStreak(int current, boolean correctThisRound) {

		// if player guessed right, add 1, else reset

		if (correctThisRound) {

		return current + 1;

		} else {

		return 0;

		}

		}



		// method 8

		/**

		* builds a win message

		* pre: who is "you" or "cpu"; round >= 1

		* post: returns a short text for a +2 win

		*/

		public static String winMsg(String who, int round) {

		// rotate messages depending on round number

		if (round % 3 == 1) return who + " wins the round: +2.";

		if (round % 3 == 2) return who + " gets it right! +2 points.";

		return who + " takes the round with a correct guess (+2).";

		}



		// method 9

		/**

		* builds a lose message

		* pre: who is "you" or "cpu"; round >= 1

		* post: returns a short message for a wrong guess

		*/

		public static String loseMsg(String who, int round) {

		// rotate small lose messages

		if (round % 3 == 1) return who + " missed.";

		if (round % 3 == 2) return who + " guessed wrong.";

		return who + " off the mark.";

		}



		// method 10

		/**

		* builds a tie message when both are correct

		* pre: round >= 1

		* post: returns a short +1/+1 tie message

		*/

		public static String tieMsg(int round) {

		// rotate small tie messages

		if (round % 3 == 1) return "both correct. tie: +1 each.";

		if (round % 3 == 2) return "nice! both right → +1 each.";

		return "shared round. each gets +1.";

		}



		// method 11

		/**

		* prints text one character at a time for animation effect

		* pre: any string

		* post: slowly prints the text for cooler display

		*/

		public static void printlnAnimated(String text) {

		// typewriter style print

		for (int i = 0; i < text.length(); i++) {

		System.out.print(text.charAt(i));

		try {

		Thread.sleep(9); // small delay per char

		} catch (InterruptedException e) {

		// ok to just print stack if interrupted

		e.printStackTrace();

		}

		}

		System.out.println(); // new line

		}



		// method 12

		/**

		* shows an ascii dice face using animation

		* pre: value between 1–6

		* post: prints the dice art

		*/

		public static void showDie(int value) {

		// get face and animate each line

		String[] die = getDieFace(value);

		for (String line : die) {

		printlnAnimated(line);

		}

		}



		// method 13

		/**

		* returns ascii-art dice faces

		* pre: 1 <= value <= 6

		* post: returns shape of die as lines

		*/

		public static String[] getDieFace(int value) {

		// return the correct 5-line face for the value

		switch (value) {

		case 1: return new String[]{

		"┌───────┐",

		"│ │",

		"│ ● │",

		"│ │",

		"└───────┘"};

		case 2: return new String[]{

		"┌───────┐",

		"│ ● │",

		"│ │",

		"│ ● │",

		"└───────┘"};

		case 3: return new String[]{

		"┌───────┐",

		"│ ● │",

		"│ ● │",

		"│ ● │",

		"└───────┘"};

		case 4: return new String[]{

		"┌───────┐",

		"│ ● ● │",

		"│ │",

		"│ ● ● │",

		"└───────┘"};

		case 5: return new String[]{

		"┌───────┐",

		"│ ● ● │",

		"│ ● │",

		"│ ● ● │",

		"└───────┘"};

		case 6: return new String[]{

		"┌───────┐",

		"│ ● ● │",

		"│ ● ● │",

		"│ ● ● │",

		"└───────┘"};

		default: return new String[]{"[error]"};

		}

		}

	}