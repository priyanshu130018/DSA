/**
 Given a graph with V vertices, represent it using an adjacency list.
 Use an ArrayList where each vertex stores its adjacent vertices
 - Time Complexity: O(V + E)
 - Space Complexity: O(V + E)
 **/

import java.util.*;

public class Adjacent_List {
    int v;
    ArrayList<Integer>[] graph;

    public Adjacent_List(int vertices) {
        this.v = vertices;
        graph = new ArrayList[v];;

        for (int i = 0; i < v; i++) {
            graph[i] = new ArrayList<>();
        }
    }

    // Add edge
    public void addEdge(int src, int dest) {
        if (src >= 0 && src < v && dest >= 0 && dest < v) {
            graph[src].add(dest);
            graph[dest].add(src);
        }
    }

    // Print adjacency list
    public void printGraph() {
        for (int i = 0; i < v; i++) {
            System.out.println(i + " -> " + graph[i]);
        }
    }

    public static void main(String[] args) {
        Adjacent_List graph = new Adjacent_List(4);

        graph.addEdge(0, 1);
        graph.addEdge(0, 2);
        graph.addEdge(1, 2);
        graph.addEdge(2, 3);

        System.out.println("Adjacency List:");
        graph.printGraph();
    }
}