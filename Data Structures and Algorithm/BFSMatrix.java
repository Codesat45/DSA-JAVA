import java.util.*;

class BFSMatrix {
    int vertices;
    int[][] matrix;

    BFSMatrix(int v) {
        vertices = v;
        matrix = new int[v][v];
    }

    void addEdgeBFS(int src, int dest) {
        matrix[src][dest] = 1;
        matrix[dest][src] = 1; // For undirected graph
    }

    void startBFS(int start) {
        boolean[] visited = new boolean[vertices];
        Queue<Integer> queue = new LinkedList<>();

        visited[start] = true;
        queue.add(start);

        while (!queue.isEmpty()) {
            int current = queue.poll();
            System.out.print(current + " ");

            // Enqueue all unvisited neighbors
            for (int i = 0; i < vertices; i++) {
                if (matrix[current][i] == 1 && !visited[i]) {
                    visited[i] = true;
                    queue.add(i);
                }
            }
        }
    }

    public static void main(String[] args) {
        BFSMatrix graph = new BFSMatrix(5);
        graph.addEdgeBFS(0, 1);
        graph.addEdgeBFS(0, 2);
        graph.addEdgeBFS(1, 3);
        graph.addEdgeBFS(2, 4);

        System.out.println("BFS traversal starting from vertex 0:");
        graph.startBFS(0);
    }
}
