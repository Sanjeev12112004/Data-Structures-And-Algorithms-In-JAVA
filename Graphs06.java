/* Cycle detection in graph(Undirected graph)  using DFS  ,  O(E+V)  also considering for connected components*/
import java.util.*;

public class Graphs06 {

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

        graph[0].add(new Edge(0, 1));
        // graph[0].add(new Edge(0, 2));
        graph[0].add(new Edge(0, 3));

        graph[1].add(new Edge(1, 0));
        graph[1].add(new Edge(1, 2));

        // graph[2].add(new Edge(2, 0));
        graph[2].add(new Edge(2, 1));

        graph[3].add(new Edge(3, 0));
        graph[3].add(new Edge(3, 4));

        graph[4].add(new Edge(4, 3));
    }

    public static boolean DetectCycle(ArrayList<Edge> graph[]) {

        boolean visit[] = new boolean[graph.length];
        for (int i = 0; i < graph.length; i++) {
            if (!visit[i]) {
                if (detectCycle_Util(graph, visit, i, -1)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean detectCycle_Util(ArrayList<Edge> graph[], boolean visit[], int curr, int parent) {

        visit[curr] = true;
        for (int i = 0; i < graph[curr].size(); i++) {
            Edge e = graph[curr].get(i);
            if (!visit[e.dst]) {//3rd case
                if (detectCycle_Util(graph, visit, e.dst, curr)) {
                    return true;
                }
            } else if (visit[e.dst] && e.dst != parent) { //1st case
                return true;
            }
            // second case mein continue automatic hoga for loop hai
        }
        return false;
    }

    public static void main(String[] args) {
        int V = 5;
        ArrayList<Edge> graph[] = new ArrayList[V];
        CreateGraph(graph);

        System.out.println(DetectCycle(graph));
    }
}
