/* Kruskal's algorithm , to find MST , t.c.= O(ElogE) */
import java.util.*;

public class Graphs19 {

    static class Edge implements Comparable<Edge> {

        int src;
        int dst;
        int wt;

        public Edge(int s, int d, int w) {
            this.src = s;
            this.dst = d;
            this.wt = w;
        }

        @Override
        public int compareTo(Edge e2) {
            return this.wt - e2.wt;
        }
    }

    static int n = 4;
    static int par[] = new int[n];
    static int rank[] = new int[n];

    public static void init() {
        for (int i = 0; i < par.length; i++) {
            par[i] = i;
        }
    }

    public static void CreateGraph(ArrayList<Edge> edges) {

        //Edge list sa represent ho raha
        edges.add(new Edge(0, 1, 10));
        edges.add(new Edge(0, 2, 15));
        edges.add(new Edge(0, 3, 30));

        edges.add(new Edge(1, 3, 40));
        edges.add(new Edge(2, 3, 50));
    }

    public static int find(int x) {
        if (x == par[x]) {
            return x;
        }
        //return find(par[x]);//or
        return par[x] = find(par[x]);
    }

    public static void union(int a, int b) {
        int parA = find(a);
        int parB = find(b);

        if (rank[parA] == rank[parB]) {
            par[parB] = parA;
            rank[parA]++;
        } else if (rank[parA] < rank[parB]) {
            par[parA] = parB;
        } else {
            par[parB] = parA;
        }
    }

    public static void KruskalsMST(ArrayList<Edge> edges, int v) {
        init();
        int finalcost = 0;
        int count = 0;
        for (int i = 0; count < v - 1; i++) {
            Edge e = edges.get(i);
            int parA = find(e.src);
            int parB = find(e.dst);

            if (parA != parB) { // parA==parB , cycle detected
                union(e.src, e.dst);
                finalcost += e.wt;
                count++;
            }
        }
        System.out.println("Cost will be : " + finalcost);
    }

    public static void main(String[] args) {
        int V = 4;
        ArrayList<Edge> edges = new ArrayList<>();
        CreateGraph(edges);
        KruskalsMST(edges, V);
    }

}
