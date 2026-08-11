package com.matcha.leetcode.hashmap;

import java.util.HashSet;
import java.util.Set;

/**
 * 349. Intersection of Two Arrays
 * <p>
 * Given two integer arrays nums1 and nums2, return an array of their intersection. Each element
 * in the result must be unique and you may return the result in any order.
 * <p>
 * Example 1:
 * Input: nums1 = [1,2,2,1], nums2 = [2,2]
 * Output: [2]
 * <p>
 * Example 2:
 * Input: nums1 = [4,9,5], nums2 = [9,4,9,8,4]
 * Output: [9,4]
 * Explanation: [4,9] is also accepted.
 */
public class LC349_IntersectionOfTwoArrays {

    /**
     * HashSet of nums1 values; collect nums2 values that appear in the set.
     * Time O(n + m), space O(n + m).
     */
    public int[] intersection(int[] nums1, int[] nums2) {
        Set<Integer> set1 = new HashSet<>();
        for (int num : nums1) {
            set1.add(num);
        }
        Set<Integer> intersection = new HashSet<>();
        for (int num : nums2) {
            if (set1.contains(num)) {
                intersection.add(num);
            }
        }
        int[] answer = new int[intersection.size()];
        int i = 0;
        for (int num : intersection) {
            answer[i++] = num;
        }
        return answer;
    }
}
