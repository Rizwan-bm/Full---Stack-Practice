import java.util.Scanner;

public class PalindromeNumber {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Enter a number: ");
            int num = input.nextInt();
            
            int original = num;
            int reversed = 0;
            
            // Build the reversed number digit by digit
            while (num > 0) {
                int digit = num % 10;
                reversed = reversed * 10 + digit;
                num = num / 10;
            }
            
            if (original >= 0 && original == reversed) {
                System.out.println(original + " is a palindrome.");
            } else {
                System.out.println(original + " is not a palindrome.");
            }
        }
    }
}