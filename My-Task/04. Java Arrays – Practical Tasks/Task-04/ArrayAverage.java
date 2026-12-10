public class ArrayAverage {
    public static void main(String[] args) {
        int[] nums = {10, 20, 30, 40, 55};
        int total = 0;

        for (int i = 0; i < nums.length; i++) {
            total += nums[i];
        }

        // Convert total to double so we don't lose decimal places in division
        double average = (double) total / nums.length;

        System.out.println("Total: " + total);
        System.out.println("Average: " + average);
    }
}