import java.util.Scanner;

public class DuplicateChars {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter a string: ");
            String str = scanner.nextLine();
            
            boolean foundAny = false;
            
            for (int i = 0; i < str.length(); i++) {
                char ch = str.charAt(i);
                
                // Make sure we report each repeating character only once
                boolean alreadyReported = false;
                for (int prev = 0; prev < i; prev++) {
                    if (str.charAt(prev) == ch) {
                        alreadyReported = true;
                        break;
                    }
                }
                if (alreadyReported) {
                    continue;
                }
                
                int totalCount = 0;
                for (int j = 0; j < str.length(); j++) {
                    if (str.charAt(j) == ch) {
                        totalCount++;
                    }
                }
                
                if (totalCount > 1) {
                    String displayChar = (ch == ' ') ? "[space]" : String.valueOf(ch);
                    System.out.println(displayChar + " appears " + totalCount + " times");
                    foundAny = true;
                }
            }
            
            if (!foundAny) {
                System.out.println("No duplicate characters found.");
            }
        }
    }
}