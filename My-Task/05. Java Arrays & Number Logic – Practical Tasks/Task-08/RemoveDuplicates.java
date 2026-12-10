public class RemoveDuplicates {
    public static void main(String[] args) {
        int[] nums = {10, 20, 10, 30, 40, 20, 50, 30};

        int[] temp = new int[nums.length];
        int uniqueCount = 0;

        for (int i = 0; i < nums.length; i++) {
            boolean alreadyAdded = false;

            for (int j = 0; j < uniqueCount; j++) {
                if (nums[i] == temp[j]) {
                    alreadyAdded = true;
                    break;
                }
            }

            if (!alreadyAdded) {
                temp[uniqueCount] = nums[i];
                uniqueCount++;
            }
        }

        // Trim unused space so the final array has the exact unique length
        int[] uniqueArray = new int[uniqueCount];
        for (int i = 0; i < uniqueCount; i++) {
            uniqueArray[i] = temp[i];
        }

        System.out.print("Array after removing duplicates: ");
        for (int i = 0; i < uniqueArray.length; i++) {
            System.out.print(uniqueArray[i] + " ");
        }
        System.out.println();
    }
}