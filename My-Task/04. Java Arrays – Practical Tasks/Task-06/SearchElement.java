import java.util.Scanner;

public class SearchElement {
    public static void main(String[] args) {
        int[] nums = {18, 42, 7, 91, 33, 65};

        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Which number are you looking for? ");
            int target = input.nextInt();

            int position = -1;
            for (int i = 0; i < nums.length; i++) {
                if (nums[i] == target) {
                    position = i;
                    break; // Stop looking once we find the first match
                }
            }

            if (position != -1) {
                System.out.println("Found " + target + " at index " + position);
            } else {
                System.out.println(target + " is not in the array.");
            }
        }
    }
}