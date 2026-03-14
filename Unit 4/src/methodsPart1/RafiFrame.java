package methodsPart1;
import java.util.Scanner;
public class RafiFrame {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner input = new Scanner(System.in); 
	}

	/*purpose: print the name in star frames
	 * pre: string parameter for the name
	 */
	public static void framName(String name) {
		int length=name . length();
		for (int i = 1;i<=length+2;i++) {
			System.out.println("*");
		}
		System.out.println("\n*"+name+"*");
		for (int i = 1;i<=length+2;i++) {
			System.out.println("*");
		}
		System.out.println("\n");
	}
}
class Main {
	public static void main(string[] args) {
		Scanner input = new Scanner(System.in);
	}
}