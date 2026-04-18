/* Cycle detection in directed graph (dfs+ visit+ stack)
t.c.,=O(E+V) */
import java.util.*;

public class Graphs08 {

    static class Edge {

        int src;
        int dst;

        public Edge(int s, int d) {
            this.src = s;
            this.dst = d;
        }
    }

    public static void CreateGraph(ArrayList<Edge> graph[], int choice) {
        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<>();
        }

        switch (choice) {
            case 1 -> {
                graph[0].add(new Edge(0, 1));
                graph[0].add(new Edge(0, 2));

                graph[1].add(new Edge(1, 3));
                graph[2].add(new Edge(2, 3));
            }
            case 2 -> {
                graph[0].add(new Edge(0, 2));
                graph[1].add(new Edge(1, 0));
                graph[2].add(new Edge(2, 3));
                graph[3].add(new Edge(3, 0));
            }
            case 3 -> {
                graph[0].add(new Edge(0, 1));
                graph[2].add(new Edge(2, 1));
                graph[2].add(new Edge(2, 3));

                graph[3].add(new Edge(3, 4));

                graph[4].add(new Edge(4, 2));
            }
        }
    }

    public static boolean isCycle(ArrayList<Edge> graph[]) {
        boolean visit[] = new boolean[graph.length];
        boolean stack[] = new boolean[graph.length];

        for (int i = 0; i < graph.length; i++) {// connected component ka liya extra loop
            if (!visit[i]) {
                if (isCycleUtil(graph, i, visit, stack)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean isCycleUtil(ArrayList<Edge> graph[], int curr, boolean visit[], boolean stack[]) {
        visit[curr] = true;
        stack[curr] = true;

        for (int i = 0; i < graph[curr].size(); i++) {
            Edge e = graph[curr].get(i);

            if (stack[e.dst]) {
                return true;
            } else if (!visit[e.dst] && isCycleUtil(graph, e.dst, visit, stack)) {
                return true;
            }
        }
        stack[curr] = false;
        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your choice graph 1,2 or 3");
        int choice = sc.nextInt();
        int V;
        if (choice == 1 || choice == 2) {
            V = 4;
        } else {
            V = 5;
        }

        ArrayList<Edge> graph[] = new ArrayList[V];
        CreateGraph(graph, choice);

        System.out.println(isCycle(graph));// for directed graph
    }

}
