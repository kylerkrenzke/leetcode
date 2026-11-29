package com.kkrenzke.leetcode

import spock.lang.Specification

class Problem283Spec extends Specification {
    def problem283 = new Problem283()

    def 'should move all zeros to right preserving order' (int[] nums, int[] expected) {
        given: 'an array of numbers'
        nums

        when: 'moveZeroes is called'
        problem283.moveZeroes(nums)

        then: 'the array matches they expected array'
        nums == expected

        where:
        nums             | expected
        [0, 1, 0, 3, 12] | [1, 3, 12, 0, 0]
        [0]              | [0]
        [1,0]            | [1, 0]
        [2, 1]           | [2, 1]
    }
}
