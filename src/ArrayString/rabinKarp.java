package ArrayString;
public class rabinKarp {
    static void rabinKarp(String text, String pat) {

        int n = text.length();
        int m = pat.length();

        int d = 256, q = 101;
        int p = 0, t = 0, h = 1;

        if (m == 0 || m > n) return;

        for (int i = 0; i < m - 1; i++)
            h = (h * d) % q;

        for (int i = 0; i < m; i++) {
            p = (d * p + pat.charAt(i)) % q;
            t = (d * t + text.charAt(i)) % q;
        }
        for (int i = 0; i <= n - m; i++) {

            if (p == t) {
                int j = 0;

                while (j < m &&
                        text.charAt(i + j) == pat.charAt(j))
                    j++;

                if (j == m)
                    System.out.println("Found at: " + i);
            }

            if (i < n - m) {
                t = (d * (t - text.charAt(i) * h)
                        + text.charAt(i + m)) % q;

                if (t < 0) t += q;
            }
        }
    }
    public static void main(String[] args) {

        String text = "abcdefg";
        String pat = "abc";
        rabinKarp(text, pat);

//        System.out.println(pat.hashCode());
    }
}
