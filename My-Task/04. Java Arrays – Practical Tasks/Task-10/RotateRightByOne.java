public class RotateRightByOne {
    public static void main(String[] args) {
        int[] nums = {10, 20, 30, 40, 50};

        if (nums.length > 1) {
            // Save the last element because shifting right will overwrite it
            int last = nums[nums.length - 1];

            for (int i = nums.length - 1; i > 0; i--) {
                nums[i] = nums[i - 1];
            }

            nums[0] = last;
        }

        System.out.print("Rotated array: ");
        for (int i = 0; i < nums.length; i++) {
            System.out.print(nums[i] + " ");
        }
        System.out.println();
    }
}