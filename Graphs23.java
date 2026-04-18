/* Articulation Point , Again using Tarjans algorithm ,  O(E+V)*/

import java.util.*;

public class Graphs23 {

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
        graph[0].add(new Edge(0, 2));
        graph[0].add(new Edge(0, 3));

        graph[1].add(new Edge(1, 0));
        graph[1].add(new Edge(1, 2));
        graph[2].add(new Edge(2, 0));
        graph[2].add(new Edge(2, 1));

        graph[3].add(new Edge(3, 0));
        graph[3].add(new Edge(3, 4));

        graph[4].add(new Edge(4, 3));
    }

    public static void dfs(ArrayList<Edge> graph[], int curr, int par, int[] dt, int low[], int time, boolean[] vis, boolean[] ap) {
        vis[curr] = true;
        dt[curr] = low[curr] = ++time;
        int children = 0;

        for (int i = 0; i < graph[curr].size(); i++) {
            Edge e = graph[curr].get(i);
            int neigh = e.dst;

            if (neigh == par) {
                continue;
            } else if (vis[neigh]) {
                low[curr] = Math.min(low[curr], dt[neigh]);
            } else {
                dfs(graph, neigh, curr, dt, low, time, vis, ap);
                low[curr] = Math.min(low[curr], low[neigh]);
                //condition1 of AP
                if (par != -1 && dt[curr] <= low[neigh]) {
                    ap[curr] = true;// index of curr in ap will be  an articulation point
                }
                children++;
            }
        }
        //condition 2 of AP
        if (par == -1 && children > 1) {
            ap[curr] = true;
        }
    }

    public static void getAP(ArrayList<Edge> graph[], int V) {
        boolean vis[] = new boolean[V];
        boolean ap[] = new boolean[V];// jaha true hoga vo articulation pt hoga already discuss , yaha implemnt kar raha

        int time = 0;
        int dt[] = new int[V];
        int low[] = new int[V];

        for (int i = 0; i < graph.length; i++) {
            if (!vis[i]) {
                dfs(graph, i, -1, dt, low, time, vis, ap);
            }
        }
        // print all articulation pts
        for (int i = 0; i < ap.length; i++) {
            if (ap[i]) {
                System.out.println("AP: " + i);
            }
        }
    }

    public static void main(String[] args) {
        int V = 5;
        ArrayList<Edge> graph[] = new ArrayList[V];
        CreateGraph(graph);

        getAP(graph, V);
    }
}
