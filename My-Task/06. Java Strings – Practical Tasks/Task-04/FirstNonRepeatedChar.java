import java.util.Scanner;

public class FirstNonRepeatedChar {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter a string: ");
            String str = scanner.nextLine();

        char uniqueChar = '\0';
        boolean foundUnique = false;

        for (int i = 0; i < str.length(); i++) {
            char candidate = str.charAt(i);
            int appearances = 0;

            for (int j = 0; j < str.length(); j++) {
                if (str.charAt(j) == candidate) {
                    appearances++;
                }
            }

            // Pick the very first character that shows up only once
            if (appearances == 1) {
                uniqueChar = candidate;
                foundUnique = true;
                break;
            }
        }

        if (foundUnique) {
            System.out.println("First non-repeated character: " + uniqueChar);
        } else {
            System.out.println("Every character repeats at least twice.");
        }

        scanner.close();
    }
}
}