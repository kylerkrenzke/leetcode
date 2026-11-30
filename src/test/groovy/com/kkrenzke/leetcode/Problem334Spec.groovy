package com.kkrenzke.leetcode

import spock.lang.Specification

class Problem334Spec extends Specification {
    def problem334 = new Problem334()

    def 'should return true if increasing triplet subsequence exists' (int[] nums) {
        given: 'an array of numbers with an increasing triplet subsequence'

        expect: 'returns true'
        problem334.increasingTriplet(nums)

        where:
        nums << [[1, 2, 3]]
    }
}
