package ArrayString;

public class PivotIndex {
    public  static int pivotIndex(int[] nums) {

        int rightSum = 0;

        // Calculate total sum
        for (int val : nums) {
            rightSum += val;
        }

        int leftSum = 0;

        for (int i = 0; i < nums.length; i++) {

            // Check before including pivot element
            if (leftSum == rightSum - nums[i]) {
                return i;
            }

            // Move current element to left side
            leftSum += nums[i];
            rightSum -= nums[i];
        }

        return -1;
    }
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        System.out.println(pivotIndex(arr));
        int[] arr2 = {1, 2, 6, 3, 4, 5};
        System.out.println(pivotIndex(arr2));
    }
}
