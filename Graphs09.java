/* Topological sorting , O(E+V) */
import java.util.*;

public class Graphs09 {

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

        graph[2].add(new Edge(2, 3));
        graph[3].add(new Edge(3, 1));
        graph[4].add(new Edge(4, 0));
        graph[4].add(new Edge(4, 1));

        graph[5].add(new Edge(5, 0));
        graph[5].add(new Edge(5, 2));
    }

    public static void topoSort_Util(ArrayList<Edge> graph[], int curr, boolean visit[], Stack<Integer> s) {
        visit[curr] = true;
        for (int i = 0; i < graph[curr].size(); i++) {
            Edge e = graph[curr].get(i);

            if (!visit[e.dst]) {
                topoSort_Util(graph, e.dst, visit, s);
            }
        }
        s.push(curr);
    }

    public static void TopologicalSort(ArrayList<Edge> graph[]) {// connected compo+ directed ka liye(agr neighbour ni hua tih)
        boolean visit[] = new boolean[graph.length];
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < graph.length; i++) {
            if (!visit[i]) {
                topoSort_Util(graph, i, visit, stack);
            }
        }

        while (!stack.isEmpty()) {
            System.out.print(stack.pop() + " ");
        }
    }

    public static void main(String[] args) {
        int V = 6;
        ArrayList<Edge> graph[] = new ArrayList[V];
        CreateGraph(graph);

        TopologicalSort(graph);
    }
}
