package com.kkrenzke.leetcode

import spock.lang.Specification

class Problem283Spec extends Specification {
    def problem283 = new Problem283()

    def 'should move all zeros to right preserving order' (int[] nums, int[] expected) {
        given: "an array of nums $nums"

        when: 'call move zeroes on nums'
        problem283.moveZeroes(nums)

        then: "nums matches expected $expected"
        nums == expected

        where:
        nums             | expected
        [0, 1, 0, 3, 12] | [1, 3, 12, 0, 0]
        [0]              | [0]
        [1,0]            | [1, 0]
        [2, 1]           | [2, 1]
    }
}
