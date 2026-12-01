package io.github.sevenlyfoma;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {

        // int numCourses = 5;
        // int[][] prerequisites = new int[][]{{1,4},{2,4},{3,1},{3,2}};

        int numCourses = 2;
        int[][] prerequisites = new int[][]{{1, 0}, {0, 1}};

        System.out.println(canFinish(numCourses, prerequisites));
    }

    public static void printConns(int[][] conns){
        for (int i = 0; i < conns.length; i++) {
            int[] x = conns[i];
            for (int j = 0; j < conns.length; j++){
                System.out.print("" + x[j] + " ");
            }
            System.out.println("");
        }
    }

    public static boolean canFinish(int numCourses, int[][] prerequisites) {
        
        int[][] connections = new int[numCourses][numCourses];

        

        for (int[] req : prerequisites){
            connections[req[0]][req[1]] = 1;
        }
        


        // printConns(connections);

        return !hasLoops(numCourses, connections);
    }

    public static boolean hasLoops(int numCourses, int[][] connection){

        int[] visited = new int[numCourses];

        int[] visited2 = new int[numCourses];

        for (int i = 0; i < numCourses; i++){
            if (visited2[i] == 0){

                // int[] recVisted = new int[numCourses];
                // recVisted[i] = 0;

                boolean hasLoops = hasLoopsRecursive(i, numCourses, connection, visited, visited2);

                // System.out.println(hasLoops);

                if (hasLoops){
                    return true;
                }

                // for (int j = 0; j < numCourses; j++){
                //     if (recVisted[j] == 1){
                //         visited[j] = 1;
                //     }
                // }

            }
        }


        return false;
    }

    public static boolean hasLoopsRecursive(int courseNo, int numCourses, int[][] connection, int[] visited, int[] visited2){

        if (visited[courseNo] == 1){
            return true;
        }

        visited[courseNo] = 1;
        visited2[courseNo] = 1;



        for (int i = 0; i < numCourses; i++){
            if (connection[courseNo][i] == 1){

                if (visited[i] == 1){
                    return true;
                }

                // int[] recVisited = new int[numCourses];

                // for (int j = 0; j < numCourses; j++){
                //     recVisited[j] = visited[j];
                // }

                if (visited2[i] == 0){
                    boolean hasLoops = hasLoopsRecursive(i, numCourses, connection, visited, visited2);

                    
                    if (hasLoops){
                        return true;
                    }
                }
                
                


            }
        }

        visited[courseNo] = 0;

        return false;
    }
}
