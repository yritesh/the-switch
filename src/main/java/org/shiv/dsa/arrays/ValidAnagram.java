package org.shiv.dsa.arrays;

import java.util.Arrays;

public class ValidAnagram {
    public static void main(String[] args) {

    }

    public boolean isAnagram(String s, String t) {
        if (s.length() == t.length()) {
            char ar[] = s.toCharArray();
            char ar2[] = t.toCharArray();
            Arrays.sort(ar);
            Arrays.sort(ar2);
            if (Arrays.equals(ar, ar2))
                return true;
        }
        return false;
    }
}
