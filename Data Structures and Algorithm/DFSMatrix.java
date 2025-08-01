import java.util.*;

class DFSMatrix {
    int vertices;
    int[][] matrix;

    DFSMatrix(int v) {
        vertices = v;
        matrix = new int[v][v];
    }

    void addEdgeDFS(int src, int dest) {
        matrix[src][dest] = 1;
        matrix[dest][src] = 1; // if undirected graph
    }

    void startDFS(int start) {
        boolean[] visited = new boolean[vertices];
        Stack<Integer> stack = new Stack<>();

        stack.push(start);

        while (!stack.isEmpty()) {
            int current = stack.pop();

            if (!visited[current]) {
                System.out.print(current + " ");
                visited[current] = true;
            }

            // Push all unvisited neighbors
            for (int i = vertices - 1; i >= 0; i--) {
                if (matrix[current][i] == 1 && !visited[i]) {
                    stack.push(i);
                }
            }
        }
    }

    public static void main(String[] args) {
        DFSMatrix graph = new DFSMatrix(5);
        graph.addEdgeDFS(0, 1);
        graph.addEdgeDFS(0, 2);
        graph.addEdgeDFS(1, 3);
        graph.addEdgeDFS(2, 4);

        System.out.println("DFS traversal starting from vertex 0:");
        graph.startDFS(0);
    }
}
