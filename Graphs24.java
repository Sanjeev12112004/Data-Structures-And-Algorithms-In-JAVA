/* Floyd Warshall Algorithm(All pairs shortest path , can handle -ve edge wts. And not work
work with -ve wt cycle but able to detect it as in bellman ford algorithm) */

public class Graphs24 {

    static final int INF = Integer.MAX_VALUE;// path not exist (unreachable as of now)

    public static void floydWarshall(int[][] graph, int V) {
        int cost[][] = new int[V][V];
        //copy initial wts into cost matrix from graph
        for (int i = 0; i < V; i++) {
            for (int j = 0; j < V; j++) {
                cost[i][j] = graph[i][j];
            }
        }

        //calc cost matrix:
        for (int via = 0; via < graph.length; via++) {
            for (int i = 0; i < V; i++) {
                for (int j = 0; j < V; j++) {

                    // avoid overflow / invalid INF addition(mtlb path exist nhi kar rhi hai i to via or via to j)
                    if (cost[i][via] == INF || cost[via][j] == INF) {
                        continue;
                    }

                    cost[i][j] = Math.min(cost[i][j], cost[i][via] + cost[via][j]);
                }
            }
        }
        // final ultimate resultant cost matrix
        System.out.println("Shortest Distance Matrix:");
        for (int i = 0; i < V; i++) {
            for (int j = 0; j < V; j++) {

                if (cost[i][j] == INF) {
                    System.out.print("INF ");
                } else {
                    System.out.print(cost[i][j] + " ");
                }
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int V = 4;

        // representing graph using adjacency matrix
        int graph[][] = {{0, 2, INF, INF},
        {1, 0, 3, INF},
        {INF, INF, 0, INF},
        {3, 5, 4, 0}};
        floydWarshall(graph, V);
    }
}
