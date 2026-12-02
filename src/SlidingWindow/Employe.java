
package SlidingWindow;
import java.util.*;

class Employee {
    public static void main(String[] args) {
        int[] skills = {11, 22, 33, 24, 15};
        System.out.println("Max employees: " + maxEmployees(skills));
    }

    public static int maxEmployees(int[] skills) {
        if (skills == null || skills.length == 0) return 0;

        Arrays.sort(skills);  // Sort first: {11, 15, 22, 24, 33}

        int left = 0;
        int maxCount = 1;

        for (int right = 0; right < skills.length; right++) {
            // Shrink window if gap > 5
            while (skills[right] - skills[left] > 5) {
                left++;
            }
            // Update max employees
            maxCount = Math.max(maxCount, right - left + 1);
        }

        return maxCount;
    }
}