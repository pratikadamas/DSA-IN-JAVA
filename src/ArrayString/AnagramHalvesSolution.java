package ArrayString;
import java.util.*;

public class AnagramHalvesSolution {
    public static  int minChanges(String s) {

        int n = s.length();
        int mid = n / 2;

        HashMap<Character, Integer> map = new HashMap<>();

        // Count first half
        for (int i = 0; i < mid; i++) {
            char ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        // Subtract second half
        for (int i = mid; i < n; i++) {
            char ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) - 1);
        }

        int changes = 0;

        for (int count : map.values()) {
            if (count > 0) {
                changes += count;
            }
        }

        return changes;
    }

    public static void main(String[] args) {

        System.out.println("Minimum changes for \"aaabbb\": " + minChanges("aaabbb")); // Expected: 3
        System.out.println("Minimum changes for \"ab\": " + minChanges("ab")); // Expected: 1
        System.out.println("Minimum changes for \"abc\": " + minChanges("abc")); // Expected: 1
        System.out.println("Minimum changes for \"mnop\": " + minChanges("mnop")); // Expected: 2
        System.out.println("Minimum changes for \"xyyx\": " + minChanges("xyyx")); // Expected: 0
//        System.out.println("Minimum changes for \"xaxbbbxx\": " + minChanges("));
    }
}
