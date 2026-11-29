package com.kkrenzke.leetcode;

public class Problem283 {
    public void moveZeroes(int[] nums) {
        int zerosSeen = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0) {
                zerosSeen += 1;
            } else if (zerosSeen > 0) {
                nums[i - zerosSeen] = nums[i];
                nums[i] = 0;
            }
        }
    }
}
