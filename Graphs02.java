/* BFS Travaersal O(V+E)   || for represent we use adjacency list infact every time we use this only */
import java.util.*;

public class Graphs02 {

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

    public static void CreateGraph(ArrayList<Edge> graph[]) {
        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<>();
        }

        // un-weighted graph diya toh sabka bydefault 1 maanege
        graph[0].add(new Edge(0, 1, 1));
        graph[0].add(new Edge(0, 2, 1));

        graph[1].add(new Edge(1, 0, 1));
        graph[1].add(new Edge(1, 3, 0));

        graph[2].add(new Edge(2, 0, 1));
        graph[2].add(new Edge(2, 4, 1));

        graph[3].add(new Edge(3, 1, 1));
        graph[3].add(new Edge(3, 4, 1));
        graph[3].add(new Edge(3, 5, 1));

        graph[4].add(new Edge(4, 2, 1));
        graph[4].add(new Edge(4, 3, 1));
        graph[4].add(new Edge(4, 5, 1));

        graph[5].add(new Edge(5, 3, 1));
        graph[5].add(new Edge(5, 4, 1));
        graph[5].add(new Edge(5, 6, 1));

        graph[6].add(new Edge(6, 5, 0));

    }

    public static void BFS(ArrayList<Edge> graph[]) {

        Queue<Integer> q = new LinkedList<>();
        boolean visit[] = new boolean[graph.length]; // by default  false sa initialise hoga

        // firstly consider zero as source vertex
        q.add(0);

        while (!q.isEmpty()) {
            int curr = q.remove();

            if (!visit[curr]) {

                System.out.print(curr + " ");
                visit[curr] = true;
                for (int i = 0; i < graph[curr].size(); i++) {
                    Edge e = graph[curr].get(i);
                    q.add(e.dst);
                }
            }
        }
    }

    public static void main(String[] args) {
        int V = 7;
        ArrayList<Edge> graph[] = new ArrayList[V];
        CreateGraph(graph);

        //eg(diagram 1) --> diagram of graph ka liya go through with notes
        BFS(graph);
    }

}
