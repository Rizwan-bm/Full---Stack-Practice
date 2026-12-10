public class ReverseArray {
    public static void main(String[] args) {
        int[] nums = {10, 20, 30, 40, 50};

        // Swap elements from the outside edges toward the middle
        int left = 0;
        int right = nums.length - 1;

        while (left < right) {
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;

            left++;
            right--;
        }

        System.out.print("Reversed array: ");
        for (int i = 0; i < nums.length; i++) {
            System.out.print(nums[i] + " ");
        }
        System.out.println();
    }
}