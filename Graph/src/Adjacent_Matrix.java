/**
 Given a graph with V vertices, represent it using an adjacency matrix.
 Use a 2D array where 1 indicates an edge and 0 indicates no edge.
 - Time Complexity: O(V^2)
 - Space Complexity: O(V^2)
 **/

public class Adjacent_Matrix {
    int v;
    int[][] adjMat;

    public Adjacent_Matrix(int vertices) {
        this.v = vertices;
        adjMat = new int[v][v];
    }

    // Add edge
    public void addEdge(int src, int dest) {
        if (src >= 0 && src < v && dest >= 0 && dest < v) {
            adjMat[src][dest] = 1;
            adjMat[dest][src] = 1;
        }
    }

    // Print matrix
    public void printMatrix() {
        for (int i = 0; i < v; i++) {
            for (int j = 0; j < v; j++) {
                System.out.print(adjMat[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Adjacent_Matrix graph = new Adjacent_Matrix(4);

        graph.addEdge(0, 1);
        graph.addEdge(0, 2);
        graph.addEdge(1, 2);
        graph.addEdge(2, 3);

        System.out.println("Adjacency Matrix:");
        graph.printMatrix();
    }
}