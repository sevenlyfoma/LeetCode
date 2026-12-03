package io.github.sevenlyfoma;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
    }

    public static int[] findRedundantConnection(int[][] edges) {

        int numNodes = edges.length;
        
        int[] root = new int[numNodes + 1];
        

        for (int i = 0; i< numNodes + 1; i++){
            root[i] = i; //Each node starts as the root of itself
        }

        // System.out.println(Arrays.toString(root));

        

        
        
        for (int[] edge: edges){
            int x = edge[0];
            int y = edge[1];

            int rx = findRoot(root, x);
            int ry = findRoot(root, y);


            if (rx == ry){
                return edge;
            }

            root[ry] = rx;


        }

        

        return null;
    }

    public static int findRoot(int[] roots, int n){
        if (roots[n] != n){
            roots[n] = findRoot(roots, roots[n]);
        }
        return roots[n];
    }
}
