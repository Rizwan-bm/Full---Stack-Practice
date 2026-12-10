public class SecondLargest {
    public static void main(String[] args) {
        int[] nums = {45, 12, 89, 89, 73, 24};

        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for (int i = 0; i < nums.length; i++) {
            int current = nums[i];

            if (current > first) {
                // Old largest becomes the second largest
                second = first;
                first = current;
            } else if (current > second && current != first) {
                // Skip duplicates of the largest number
                second = current;
            }
        }

        System.out.println("Largest: " + first);
        if (second != Integer.MIN_VALUE) {
            System.out.println("Second largest: " + second);
        } else {
            System.out.println("There is no second largest element.");
        }
    }
}