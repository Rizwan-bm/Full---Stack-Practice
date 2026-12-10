import java.util.Scanner;

public class LongestWord {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter a sentence: ");
            String sentence = scanner.nextLine();
            
            String word = "";
            String longest = "";
            
            for (int i = 0; i <= sentence.length(); i++) {
                char ch = (i < sentence.length()) ? sentence.charAt(i) : ' ';
                
                if (ch != ' ') {
                    word += ch;
                } else {
                    if (word.length() > longest.length()) {
                        longest = word;
                    }
                    word = "";
                }
            }
            
            if (!longest.isEmpty()) {
                System.out.println("Longest word: " + longest + " (" + longest.length() + " characters)");
            } else {
                System.out.println("No words entered.");
            }
        }
    }
}