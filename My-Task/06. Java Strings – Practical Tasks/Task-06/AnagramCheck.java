import java.util.Scanner;

public class AnagramCheck {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter first string: ");
            String s1 = scanner.nextLine();
            
            System.out.print("Enter second string: ");
            String s2 = scanner.nextLine();
            
            String clean1 = s1.replace(" ", "").toLowerCase();
            String clean2 = s2.replace(" ", "").toLowerCase();
            
            boolean areAnagrams = (clean1.length() == clean2.length());
            
            if (areAnagrams) {
                boolean[] matchedIndex = new boolean[clean2.length()];
                
                for (int i = 0; i < clean1.length(); i++) {
                    char c1 = clean1.charAt(i);
                    boolean foundMatch = false;
                    
                    for (int j = 0; j < clean2.length(); j++) {
                        if (!matchedIndex[j] && clean2.charAt(j) == c1) {
                            matchedIndex[j] = true;
                            foundMatch = true;
                            break;
                        }
                    }
                    
                    if (!foundMatch) {
                        areAnagrams = false;
                        break;
                    }
                }
            }
            
            if (areAnagrams) {
                System.out.println("Result: They are anagrams.");
            } else {
                System.out.println("Result: They are not anagrams.");
            }
        }
    }
}