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
        int[][] edges = new int[][]{{1, 2}, {1, 3}, {2, 3}};

        int[] out = new int[]{2,3};

        assertArrayEquals(out, App.findRedundantConnection(edges));
    }

    @Test
    public void sampleTest2()
    {
        int[][] edges = new int[][]{{1, 2}, {2, 3}, {3, 4}, {1, 4}, {1, 5}};
        
        int[] out = new int[]{1, 4};

        assertArrayEquals(out, App.findRedundantConnection(edges));
    }
}
