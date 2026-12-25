package org.shiv.dsa.arrays;

import java.util.Arrays;
import java.util.HashMap;

public class TwoSum {

    public static void main(String[] args) {
        int[] nums = {2,7,11,15};
        int target = 9;
        int[] x = twoSumMap(nums, target);
        System.out.println("["+x[0]+","+x[1]+"]");
    }

    public static int[] twoSum(int[] nums, int target) {
        for (int k = 0; k < nums.length - 1; k++) {
            int temp = target - nums[k];
            for (int i = k+1; i < nums.length; i++) {
                if (temp == nums[i]) {
                    return new int[]{k, i};
                }
            }
        }
        return new int[]{-1,-1};
    }
    public static int[] twoSumMap(int[] nums, int target) {
        HashMap<Integer, Integer> ha = new HashMap<>();
        for(int x = 0; x<nums.length; x++){
            if(ha.containsKey(target-nums[x])){
                if(x == ha.get(target-nums[x])){
                    continue;
                }
                return new int[] {x, ha.get(target-nums[x])};

            }
            ha.put(nums[x], x);
        }
        return new int[] {-1,-1};
    }
}
