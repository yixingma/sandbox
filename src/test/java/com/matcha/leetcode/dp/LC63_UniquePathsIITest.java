package com.matcha.leetcode.dp;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class LC63_UniquePathsIITest {

    private final LC63_UniquePathsII solver = new LC63_UniquePathsII();

    @Test
    public void testExamples() {
        assertEquals(2, solver.uniquePathsWithObstacles(new int[][]{
                {0, 0, 0},
                {0, 1, 0},
                {0, 0, 0}
        }));
        assertEquals(1, solver.uniquePathsWithObstacles(new int[][]{
                {0, 1},
                {0, 0}
        }));
    }

    @Test
    public void testEdgeCases() {
        assertEquals(1, solver.uniquePathsWithObstacles(new int[][]{{0}}));
        assertEquals(0, solver.uniquePathsWithObstacles(new int[][]{{1}}));
        assertEquals(0, solver.uniquePathsWithObstacles(new int[][]{
                {1, 0},
                {0, 0}
        }));
        assertEquals(0, solver.uniquePathsWithObstacles(new int[][]{
                {0, 0},
                {0, 1}
        }));
        assertEquals(0, solver.uniquePathsWithObstacles(new int[][]{
                {0, 1},
                {1, 0}
        }));
        assertEquals(0, solver.uniquePathsWithObstacles(new int[][]{
                {0, 1, 0}
        }));
    }
}
