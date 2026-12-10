
public class RemoveDuplicates {
    public static void main(String[] args) {
        int[] nums = {10, 20, 10, 30, 40, 20, 50, 30};

        // At worst, every element is unique, so this size is safe
        int[] tempUnique = new int[nums.length];
        int count = 0;

        for (int i = 0; i < nums.length; i++) {
            boolean seenBefore = false;

            // Check if we already saved this number
            for (int j = 0; j < count; j++) {
                if (nums[i] == tempUnique[j]) {
                    seenBefore = true;
                    break;
                }
            }

            if (!seenBefore) {
                tempUnique[count] = nums[i];
                count++;
            }
        }

        // Copy into a right-sized array so there are no trailing zeros
        int[] uniqueNums = new int[count];
        System.arraycopy(tempUnique, 0, uniqueNums, 0, count);

        System.out.print("Array without duplicates: ");
        for (int i = 0; i < uniqueNums.length; i++) {
            System.out.print(uniqueNums[i] + " ");
        }
        System.out.println();
    }
}