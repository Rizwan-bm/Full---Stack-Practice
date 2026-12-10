import java.util.Scanner;

public class RemoveDuplicateChars {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter a string: ");
            String input = scanner.nextLine();
            
            String withoutDuplicates = "";
            
            for (int i = 0; i < input.length(); i++) {
                char ch = input.charAt(i);
                boolean exists = false;
                
                // Keep only the first time each character appears
                for (int j = 0; j < withoutDuplicates.length(); j++) {
                    if (withoutDuplicates.charAt(j) == ch) {
                        exists = true;
                        break;
                    }
                }
                
                if (!exists) {
                    withoutDuplicates += ch;
                }
            }
            
            System.out.println("Without duplicates: " + withoutDuplicates);
        }
    }
}