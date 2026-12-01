package io.github.sevenlyfoma;

import static org.junit.Assert.assertArrayEquals;
import org.junit.Test;

/**
 * Unit test for simple App.
 */
public class AppTest 
{
    /**
     * Rigorous Test :-)
     */
    @Test
    public void sampleTest1()
    {
        int numCourses = 2;
        int[][] prerequisites = new int[][]{{1, 0}};

        int[]  ans = new int[]{0, 1};


        assertArrayEquals(ans, App.findOrder(numCourses, prerequisites));
    }

    @Test
    public void sampleTest2()
    {
        int numCourses = 4;
        int[][] prerequisites = new int[][]{{1, 0}, {2, 0}, {3, 1}, {3, 2}};

        int[] ans1 = new int[]{0,2,1,3};
        int[] ans = new int[]{0,1,2,3};

        assertArrayEquals(ans, App.findOrder(numCourses, prerequisites));
    }
}
