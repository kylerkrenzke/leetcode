package com.kkrenzke.leetcode

import spock.lang.Specification

class Problem238Spec extends Specification {
    def 'should calculate product of array except self' (int[] nums, int[] expected) {
        given:
        def problem238 = new Problem238()

        expect:
        problem238.productExceptSelf(nums) == expected

        where:
        nums | expected
        [1, 2, 3, 4]   | [24, 12, 8, 6]
        [-1,1,0,-3,3]  | [0,0,9,0,0]
    }
}
