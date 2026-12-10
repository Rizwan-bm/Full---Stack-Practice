public class SmallestElement {
    public static void main(String[] args) {
        int[] nums = {24, 89, 12, 56, 94, 37};

        // Start by treating the first item as the smallest
        int smallest = nums[0];

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] < smallest) {
                smallest = nums[i];
            }
        }

        System.out.println("Smallest element in the array: " + smallest);
    }
}