package ArrayString;
//Total number of sub arrays for an array of size n = n(n+1)/2
class MaximumSubArraySum {
    public static void main(String[] args) {
        int MAX=Integer.MIN_VALUE;
        int arr[] = {1, 2, -3, 4, -5, 6};

        // Outer loop for starting index
        for (int i = 0; i < arr.length; i++) {
            // Inner loop for ending index
            for (int j = i; j < arr.length; j++) {
                int sum=0;
                // Print subarray from i to j
                for (int k = i; k <= j; k++) {
                    sum+=arr[k];
                    System.out.print(arr[k] + " ");
                }
                MAX=Math.max(sum,MAX);
                System.out.println(); // New line after each subarray
            }
        }
        System.out.println("maximum sum is "+ MAX);
    }
}
