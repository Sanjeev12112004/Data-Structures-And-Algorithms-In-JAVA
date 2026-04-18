/* Same previous code but graph will little different due to which our code will little clean 
but time complexity remain same i.e O(EV) */

import java.util.ArrayList;

public class Graphs14 {

    static class Edge {

        int src;
        int dst;
        int wt;

        public Edge(int s, int d, int w) {
            this.src = s;
            this.dst = d;
            this.wt = w;
        }
    }

    public static void CreateGraph2(ArrayList<Edge> graph) {

        graph.add(new Edge(0, 1, 2));
        graph.add(new Edge(0, 2, 4));

        graph.add(new Edge(1, 2, -4));
        graph.add(new Edge(2, 3, 2));

        graph.add(new Edge(3, 4, 4));
        graph.add(new Edge(4, 1, -1));

    }

    public static void BellmanFord(ArrayList<Edge> graph, int src, int V) {
        int dist[] = new int[V];
        for (int i = 0; i < dist.length; i++) {
            if (i != src) {
                dist[i] = Integer.MAX_VALUE;
            }
        }

        for (int i = 0; i < V - 1; i++) {
            for (int j = 0; j < graph.size(); j++) {
                Edge e = graph.get(j);

                int u = e.src;
                int v = e.dst;
                int wt = e.wt;

                if ((dist[u] != Integer.MAX_VALUE) && (dist[u] + wt < dist[v])) {
                    dist[v] = dist[u] + wt;
                }
            }
        }

        //print distances
        for (int i = 0; i < dist.length; i++) {
            System.out.print(dist[i] + " ");
        }
    }

    public static void main(String[] args) {
        int V = 5;
        ArrayList<Edge> graph = new ArrayList<>();
        CreateGraph2(graph);

        BellmanFord(graph, 0, V);
    }
}
