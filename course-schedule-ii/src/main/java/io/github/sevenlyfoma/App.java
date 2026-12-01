package io.github.sevenlyfoma;

import java.util.ArrayDeque;
import java.util.Arrays;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        int numCourses = 4;
        int[][] prerequisites = new int[][]{{1, 0}, {2, 0}, {3, 1}, {3, 2}};

        System.out.println(Arrays.toString(findOrder(numCourses, prerequisites)));
    }

    public static void printMat(int[][] mat){
        for (int i = 0; i < mat.length; i++){
            int[] line = mat[i];
            for (int j = 0; j < line.length; j++){
                System.out.print("" + line[j] + " ");
            }
            System.out.println("");
        }
    }

    public static int[] findOrder(int numCourses, int[][] prerequisites) {
        int[] order = new int[numCourses];


        int[][] adjMat = new int[numCourses][numCourses];

        int[] indegrees = new int[numCourses];

        for (int i = 0; i < prerequisites.length; i++){
            int[] preReq = prerequisites[i];

            adjMat[preReq[0]][preReq[1]] = 1;

            indegrees[preReq[0]] = indegrees[preReq[0]]  + 1;
        }

        // printMat(adjMat);

        // System.out.println("" + Arrays.toString(indegrees));

        int numProcessed = 0;

        ArrayDeque<Integer> aDeque = new ArrayDeque<Integer>();

        for (int i = 0; i < numCourses; i++){
            if (indegrees[i] == 0){
                aDeque.add(i);
            }
        }

        while (!aDeque.isEmpty()){

            int n = aDeque.poll();

            order[numProcessed] = n;
            numProcessed++;

            for (int i = 0; i < numCourses; i++){
                if (adjMat[i][n] == 1){
                    indegrees[i] = indegrees[i] - 1;

                    if (indegrees[i] == 0){
                        aDeque.add(i);
                    }
                }
            }
            
        }

        if (numCourses != numProcessed){
            int[] ret = new int[0];
            return ret;
        }
        

        


        return order;
    }

}
