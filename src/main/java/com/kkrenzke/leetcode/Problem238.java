package com.kkrenzke.leetcode;

public class Problem238 {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] prefixes = new int[n];
        int[] suffixes = new int[n];

        int acc = 1;
        for (int i = 0; i < n; i++) {
            prefixes[i] = acc;
            acc = acc * nums[i];
        }

        acc = 1;
        for (int i = n - 1; i >= 0; i--) {
            suffixes[i] = acc;
            acc = acc * nums[i];
        }

        int[] answers = new int[n];
        for (int i = 0; i < n; i++) {
            answers[i] = suffixes[i] * prefixes[i];
        }
        return answers;
    }
}
