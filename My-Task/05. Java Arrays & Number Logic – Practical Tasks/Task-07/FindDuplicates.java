public class FindDuplicates {
    public static void main(String[] args) {
        int[] nums = {4, 7, 2, 7, 9, 4, 1, 4};

        System.out.print("Duplicate elements: ");
        boolean hasDuplicates = false;

        for (int i = 0; i < nums.length; i++) {
            // Check if nums[i] already appeared earlier so we don't print it twice
            boolean seenEarlier = false;
            for (int k = 0; k < i; k++) {
                if (nums[k] == nums[i]) {
                    seenEarlier = true;
                    break;
                }
            }
            if (seenEarlier) {
                continue;
            }

            // Look ahead to see if it repeats later in the array
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] == nums[j]) {
                    System.out.print(nums[i] + " ");
                    hasDuplicates = true;
                    break;
                }
            }
        }

        if (!hasDuplicates) {
            System.out.print("None");
        }
        System.out.println();
    }
}