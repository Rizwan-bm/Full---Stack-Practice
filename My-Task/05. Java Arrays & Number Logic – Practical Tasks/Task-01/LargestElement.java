public class LargestElement {
    public static void main(String[] args) {
        int[] nums = {24, 89, 12, 56, 94, 37};

        // Start with the first element as the biggest so far
        int biggest = nums[0];

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > biggest) {
                biggest = nums[i];
            }
        }

        System.out.println("Largest element in the array: " + biggest);
    }
}