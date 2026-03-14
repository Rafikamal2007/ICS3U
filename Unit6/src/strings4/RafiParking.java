package strings4;

import java.util.*;

public class RafiParking {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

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
    }
}

