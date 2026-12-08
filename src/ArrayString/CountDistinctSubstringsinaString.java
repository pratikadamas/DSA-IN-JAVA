package ArrayString;

import java.util.HashSet;

public class CountDistinctSubstringsinaString {

    public static  int countDistinctSubstrings(String S)
    {
        HashSet<String> set = new HashSet<>();

        for (int i = 0; i < S.length(); i++)
        {
            for(int j=i+1;j<=S.length();j++) //Because the second argument of substring(i, j) is excluded.
            {
                set.add(S.substring(i,j));
            }
        }
        return set.size();
    }


    public static void main(String[] args) {

        String str = "abc";
        int n = str.length();
        int distinctCount = countDistinctSubstrings(str);
        System.out.println("Number of distinct substrings: " + distinctCount);
    }
}
