package com.matcha.leetcode.monotonic_stack.histogram;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * 84. Largest Rectangle in Histogram
 * <p>
 * Given an array of integers heights representing the histogram's bar height where the width of each
 * bar is 1, return the area of the largest rectangle in the histogram.
 * <p>
 * Example 1:
 * Input: heights = [2,1,5,6,2,3]
 * Output: 10
 * Explanation: The largest rectangle has area 10 (heights 5 and 6).
 * <p>
 * Example 2:
 * Input: heights = [2,4]
 * Output: 4
 */
public class LC84_LargestRectangleInHistogram {

    /**
     * Monotonic increasing stack of indices; append sentinel height 0 to flush remaining bars.
     * Time O(n), space O(n).
     */
    public int largestRectangleArea(int[] heights) {
        if (heights == null || heights.length == 0) {
            return 0;
        }
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(-1);
        int maxArea = 0;
        for (int i = 0; i <= heights.length; i++) {
            int currentHeight = i == heights.length ? 0 : heights[i];
            while (stack.peek() != -1 && currentHeight < heights[stack.peek()]) {
                int height = heights[stack.pop()];
                int width = i - stack.peek() - 1;
                maxArea = Math.max(maxArea, height * width);
            }
            stack.push(i);
        }
        return maxArea;
    }

    /*
     * Notes: the two sentinels in this monotonic stack solution
     *
     * There are two sentinels, not just one:
     * 1) Left sentinel:  stack.push(-1) at the start
     * 2) Right sentinel: currentHeight = 0 when i == heights.length
     *
     * Why push -1 first?
     * - The stack stores indices of bars in increasing height order.
     * - When we pop a bar at index "mid", width = i - stack.peek() - 1.
     *   That means: from (left boundary + 1) to (right boundary - 1), where
     *   left boundary = stack.peek() and right boundary = i.
     * - For the first bar(s) on the left, there is no real previous index in the stack.
     *   Using -1 as a fake "bar before index 0" makes the width formula work:
     *     width = i - (-1) - 1 = i
     *   So a bar popped at index 0 correctly spans from 0 to i-1.
     *
     * Example: heights = [2, 1], i = 1, pop index 0 (height 2)
     * - stack before pop: [-1, 0]
     * - after pop: [-1]
     * - width = 1 - (-1) - 1 = 1  -> rectangle is just bar 0
     *
     * Why the while condition uses stack.peek() != -1?
     * - -1 is not a real bar, so we must never pop it.
     * - It only exists to mark the left edge of the histogram.
     *
     * Why append height 0 at the end (i == heights.length)?
     * - Any bars still on the stack never saw a shorter bar to their right.
     * - Processing a final height of 0 forces every remaining index to be popped,
     *   extending each rectangle all the way to the end of the array.
     *
     * Example: heights = [2, 4]
     * - After i = 0: stack = [-1, 0]
     * - After i = 1: stack = [-1, 0, 1]
     * - At i = 2 with height 0:
     *     pop 1 -> width = 2 - 0 - 1 = 1, area = 4
     *     pop 0 -> width = 2 - (-1) - 1 = 2, area = 4
     *
     * One-line intuition
     * - -1 is a virtual left boundary; 0 at the end is a virtual right boundary.
     * - Together they let one uniform formula compute width for every popped bar.
     */
}
