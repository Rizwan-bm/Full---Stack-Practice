public class ArraySum {
    public static void main(String[] args) {
        int[] nums = {15, 25, 15, 30, 20};
        int total = 0;

        // Add each number into total one by one
        for (int i = 0; i < nums.length; i++) {
            total += nums[i];
        }

        System.out.println("Sum of all elements: " + total);
    }
}