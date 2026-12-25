package org.shiv.dsa.arrays;

import java.util.HashMap;
import java.util.Map;

public class LongestCommonPrefix {

    public static void main(String[] args) {
        String[] strs = new String[]{"flower","flow","flight"};
        String res = longestCommonPrefix(strs);
        System.out.println(res);
    }

    public static String longestCommonPrefix(String[] strs) {
        StringBuilder res = new StringBuilder();
        int temp = strs[0].length();
        for (int i = 0; i < temp; i++) {
            for (int j = 0; j < strs.length - 1; j++) {
                if (temp > strs[j + 1].length()) {
                    temp = strs[j + 1].length();
                    if (temp <= i) {
                        return res.toString();
                    }
                }
                if (strs[j].charAt(i) == strs[j + 1].charAt(i)) {

                } else {
                    return res.toString();
                }
            }
            res.append(String.valueOf(strs[0].charAt(i)));
        }
        return res.toString();
    }

    public static String longestCommonPrefixSecond(String[] strs) {
        StringBuilder res = new StringBuilder();
        Map<String, Integer> counterMap =new HashMap<>();
        int len = strs[0].length();
        int pos = 0;
        for(int i = 1; i< strs.length; i++){
            if(len > strs[i].length()) {
                len = strs[i].length();
                pos = i;
            }
        }
        for(int i = 0; i<strs[pos].length(); i++){
            for(int j = 0; j<strs.length; j++){
                if(j == pos){
                    continue;
                }
                if(!strs[j].substring(0,i+1).equals(strs[pos].substring(0,i+1))){
                    return res.toString();
                }
            }
            res = new StringBuilder(strs[pos].substring(0,i+1));
        }
        return res.toString();
    }


}
