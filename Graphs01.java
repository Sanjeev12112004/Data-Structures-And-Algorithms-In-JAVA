/* Basic understanding 
   Creating a graph data structure ( representing using adjacency list)
   adjacency list = list if lists i.e.,(  array of ArrayList<Edge> ) */

import java.util.*;

public class Graphs01 {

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

    public static void main(String[] args) {
        /*          5
                0-----------1
                           / \ 
                       5  /   \ 3
                         /     \ 
                        2-------3
                        |  1
                        |
                      2 |
                        |
                        4 
         */

        int V = 5;
        ArrayList<Edge> graph[] = new ArrayList[V]; // abhi hr mein null hoga --> sab idx pe new arraylist banega bollo ya usse initialise hoga
        for (int i = 0; i < V; i++) {
            graph[i] = new ArrayList<>();
        }

        //0-Vertex(1 edge)
        graph[0].add(new Edge(0, 1, 5));

        //1-Vertex( 3 edges)
        graph[1].add(new Edge(1, 0, 5));
        graph[1].add(new Edge(1, 3, 3));
        graph[1].add(new Edge(1, 2, 1));

        //2-Vertex(3 edges)
        graph[2].add(new Edge(2, 1, 1));
        graph[2].add(new Edge(2, 3, 1));
        graph[2].add(new Edge(2, 4, 2));

        // 3-vertex(2 edges)
        graph[3].add(new Edge(3, 1, 3));
        graph[3].add(new Edge(3, 2, 1));

        //4-vertex(1 edge)
        graph[4].add(new Edge(4, 2, 2));

        //now suppose we have to print neighbours of 2
        for (int i = 0; i < graph[2].size(); i++) {
            Edge e = graph[2].get(i);
            System.out.println(e.dst);
        }

    }

}
