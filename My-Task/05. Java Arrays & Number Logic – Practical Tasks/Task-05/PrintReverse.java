public class PrintReverse {
    public static void main(String[] args) {
        int[] nums = {5, 15, 25, 35, 45};

        // Print backwards from the last index to index 0 without changing the array
        System.out.print("Elements in reverse order: ");
        for (int i = nums.length - 1; i >= 0; i--) {
            System.out.print(nums[i] + " ");
        }
        System.out.println();
    }
}