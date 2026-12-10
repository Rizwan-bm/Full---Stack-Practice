import java.util.Scanner;

public class CharacterFrequency {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter a string: ");
            String text = scanner.nextLine();
            
            System.out.println("Character count:");
            
            for (int i = 0; i < text.length(); i++) {
                char ch = text.charAt(i);
                
                boolean seenBefore = false;
                for (int k = 0; k < i; k++) {
                    if (text.charAt(k) == ch) {
                        seenBefore = true;
                        break;
                    }
                }
                if (seenBefore) {
                    continue;
                }
                
                int count = 0;
                for (int j = 0; j < text.length(); j++) {
                    if (text.charAt(j) == ch) {
                        count++;
                    }
                }
                
                if (ch == ' ') {
                    System.out.println("' ' : " + count);
                } else {
                    System.out.println("'" + ch + "' : " + count);
                }
            }
        }
    }
}