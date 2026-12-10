import java.util.Scanner;

public class ReverseWordOrder {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter a sentence: ");
            String sentence = scanner.nextLine().trim();

            if (sentence.isEmpty()) {
                System.out.println("Reversed sentence: ");
                return;
            }

        String[] words = sentence.split("\\s+");
        String output = "";

        // Append words from last to first while keeping each word's letters intact
        for (int i = words.length - 1; i >= 0; i--) {
            output += words[i];
            if (i > 0) {
                output += " ";
            }
        }

        System.out.println("Reversed sentence: " + output);
        scanner.close();
    }
}
}