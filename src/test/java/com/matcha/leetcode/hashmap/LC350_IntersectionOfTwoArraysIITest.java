package com.matcha.leetcode.hashmap;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import static org.junit.jupiter.api.Assertions.*;

public class LC350_IntersectionOfTwoArraysIITest {

    private final LC350_IntersectionOfTwoArraysII solver = new LC350_IntersectionOfTwoArraysII();

    @Test
    public void testIntersectBasic() {
        int[] res1 = solver.intersect(new int[]{1, 2, 2, 1}, new int[]{2, 2});
        Arrays.sort(res1);
        assertArrayEquals(new int[]{2, 2}, res1);

        int[] res2 = solver.intersect(new int[]{4, 9, 5}, new int[]{9, 4, 9, 8, 4});
        Arrays.sort(res2);
        assertArrayEquals(new int[]{4, 9}, res2);
    }

    @Test
    public void testIntersectNoCommon() {
        int[] res = solver.intersect(new int[]{1, 2, 3}, new int[]{4, 5, 6});
        assertArrayEquals(new int[0], res);
    }

    @Test
    public void testIntersectDuplicates() {
        int[] res = solver.intersect(new int[]{1, 1, 1, 1}, new int[]{1, 1});
        Arrays.sort(res);
        assertArrayEquals(new int[]{1, 1}, res);
    }
}
