package SlidingWindow;

public class BankTransaction {

    public  static int countIncreasingSegments(int[] transactionValues, int k) {

        int n = transactionValues.length;

        if (k == 1) return n;

        int count = 0;
        int increasing = 1;

        for (int i = 1; i < n; i++) {

            if (transactionValues[i] > transactionValues[i - 1]) {
                increasing++;
            } else {
                increasing = 1;
            }

            if (increasing >= k) {
                count++;
            }
        }

        return count;
    }
    public static void main(String[] args) {

        int[] transactionValues = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int k = 3;
        System.out.println(countIncreasingSegments(transactionValues, k));

    }
}
