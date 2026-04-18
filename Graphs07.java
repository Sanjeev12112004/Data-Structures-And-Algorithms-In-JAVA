/* Given graph is bipartite or not (graph coloring + BFS)
time complexity= O(E+V)  */

import java.util.*;

public class Graphs07 {

    static class Edge {

        int src;
        int dst;

        public Edge(int s, int d) {
            this.src = s;
            this.dst = d;
        }
    }

    public static void CreateGraph(ArrayList<Edge> graph[]) {
        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<>();
        }

        // diagram 1 
        graph[0].add(new Edge(0, 1));
        graph[0].add(new Edge(0, 2));

        graph[1].add(new Edge(1, 0));
        graph[1].add(new Edge(1, 3));

        graph[2].add(new Edge(2, 0));
        graph[2].add(new Edge(2, 4));

        graph[3].add(new Edge(3, 1));
        //graph[3].add(new Edge(3, 4));

        graph[4].add(new Edge(4, 2));
        //graph[4].add(new Edge(4, 3));

    }

    public static boolean IsBipartite(ArrayList<Edge> graph[]) {
        int color[] = new int[graph.length];
        for (int i = 0; i < graph.length; i++) {
            color[i] = -1;
        }

        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < graph.length; i++) {// connected component
            if (color[i] == -1) {

                q.add(i);
                color[i] = 0;
                while (!q.isEmpty()) {// BFS
                    int curr = q.remove();

                    for (int j = 0; j < graph[curr].size(); j++) {
                        Edge e = graph[curr].get(j);

                        if (color[e.dst] == -1) {
                            int nextColor = color[curr] == 0 ? 1 : 0;
                            color[e.dst] = nextColor;
                            q.add(e.dst);
                        } else if (color[e.dst] == color[curr]) {
                            return false;
                        }
                        // jis case mein sahi color assign hua usme do nothing
                    }
                }
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int V = 5;
        ArrayList<Edge> graph[] = new ArrayList[V];
        CreateGraph(graph);

        System.out.println(IsBipartite(graph));
    }
}
