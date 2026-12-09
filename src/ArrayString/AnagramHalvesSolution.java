package ArrayString;
import java.util.Arrays;

public class AnagramHalvesSolution {
    public static int minChanges(String s) {

        int n = s.length();
        int mid = n / 2;

        char[] a = s.substring(0, mid).toCharArray();
        char[] b = s.substring(mid).toCharArray();

        Arrays.sort(a);
        Arrays.sort(b);

        int count = 0;

        for (int i = 0; i < mid; i++) {
            if (a[i] != b[i]) {
                count++;
            }
        }

        return count;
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
