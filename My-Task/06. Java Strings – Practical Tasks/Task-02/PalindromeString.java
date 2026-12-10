import java.util.Scanner;

public class PalindromeString {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter a word or phrase: ");
            String text = scanner.nextLine();
            
            String normalized = text.toLowerCase();
            int left = 0;
            int right = normalized.length() - 1;
            boolean matches = true;
            
            // Check matching characters from both ends toward the middle
            while (left < right) {
                if (normalized.charAt(left) != normalized.charAt(right)) {
                    matches = false;
                    break;
                }
                left++;
                right--;
            }
            
            if (matches) {
                System.out.println(text + " is a palindrome.");
            } else {
                System.out.println(text + " is not a palindrome.");
            }
        }
    }
}