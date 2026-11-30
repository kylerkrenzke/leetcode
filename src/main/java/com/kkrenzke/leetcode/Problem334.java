package com.kkrenzke.leetcode;

public class Problem334 {
    public boolean increasingTriplet(int[] nums) {
        if (nums.length < 3) {
            return false;
        }

        int pos1 = Integer.MAX_VALUE;
        int pos2 = Integer.MAX_VALUE;
        for (int num : nums) {
            if (num <= pos1) {
                pos1 = num;
            } else if (num <= pos2) {
                pos2 = num;
            } else {
                return true;
            }
        }
        return false;
    }
}
