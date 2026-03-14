package strings4;

import java.io.*;
import java.util.*;

public class RafiParkingFromFile {
    public static void main(String[] args) throws IOException {

        Scanner in = new Scanner(new File("Parking.txt"));

        int N = Integer.parseInt(in.nextLine());
        String yesterday = in.nextLine();
        String today = in.nextLine();

        int count = 0;

        for (int i = 0; i < N; i++) {
            if (yesterday.charAt(i) == 'C' && today.charAt(i) == 'C') {
                count++;
            }
        }

        System.out.println(count);

        in.close();
    }
}

