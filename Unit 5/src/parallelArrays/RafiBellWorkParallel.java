package parallelArrays;

public class RafiBellWorkParallel {
    public static void main(String[] args) {

        // Step 1: Initialize names array
        String[] names = {"Ava", "Bob", "Cal", "Dan", "Earl", "Finn", "Gary", "Han"};

        // Step 2: Initialize ages array with random numbers from 14 to 22
        int[] ages = new int[names.length];
        for (int i = 0; i < ages.length; i++) {
            ages[i] = (int) (Math.random() * (22 - 14 + 1)) + 14;
        }

        // Step 3: Output names and ages in two columns
        System.out.println("Name\tAge");
        for (int i = 0; i < names.length; i++) {
            System.out.println(names[i] + "\t" + ages[i]);
        }

        // Step 4: Output names of students older than 18
        System.out.print("\nStudents older than 18: ");
        for (int i = 0; i < ages.length; i++) {
            if (ages[i] > 18) {
                System.out.print(names[i] + " ");
            }
        }

        // ---------- PART 2 ----------
        System.out.println("\n\n--- Part 2 ---");

        // Step 5: Initialize category and evenOdd arrays
        String[] category = new String[names.length];
        String[] evenOdd = new String[names.length];

        for (int i = 0; i < names.length; i++) {
            if (ages[i] >= 18)
                category[i] = "Adult";
            else
                category[i] = "Youth";

            if (ages[i] % 2 == 0)
                evenOdd[i] = "Even";
            else
                evenOdd[i] = "Odd";
        }

        // Step 6: Output all four arrays in columns
        System.out.println("Name\tAge\tCategory\tEven/Odd");
        for (int i = 0; i < names.length; i++) {
            System.out.println(names[i] + "\t" + ages[i] + "\t" + category[i] + "\t\t" + evenOdd[i]);
        }
    }
}
