package org.shiv.dsa.arrays;

import java.util.HashSet;
import java.util.Set;

public class ContainsDuplicate {

    public static void main(String[] args) {
        int[] arr = new int[] {1,2,3,3};
        System.out.println(hasDuplicate(arr));
    }

    public static boolean hasDuplicate(int[] nums) {
        Set<Integer> seen = new HashSet<>((int) (nums.length/0.75) + 1);
        for (int val : nums) {
            if (!seen.add(val)) {
                return true;
            }
        }
        return false;
    }
}
