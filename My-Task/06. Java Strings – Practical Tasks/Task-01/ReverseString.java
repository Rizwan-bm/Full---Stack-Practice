import java.util.Scanner;

public class ReverseString {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter text: ");
            String input = scanner.nextLine();
            
            // Walk backward from the last character to the first
            String reversed = "";
            for (int i = input.length() - 1; i >= 0; i--) {
                reversed += input.charAt(i);
            }
            
            System.out.println("Reversed text: " + reversed);
        }
    }
}