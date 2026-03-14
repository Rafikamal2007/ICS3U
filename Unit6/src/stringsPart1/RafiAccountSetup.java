package stringsPart1;

import java.util.Scanner;

public class RafiAccountSetup {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a user name: ");
        String username = input.next();
        username = username.toLowerCase();

        System.out.print("Enter password that is at least 8 characters: ");
        String password = input.next();

        while (password.length() < 8) {
            System.out.print("Enter password that is at least 8 characters: ");
            password = input.next();
        }

        System.out.println("Your username is " + username + 
                           " and your password is " + password + ".");
    }
}

