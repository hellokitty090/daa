import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class HamiltonianCycle {
    private static boolean isSafe(int vertex, int[][] adjacencyMatrix,
            List<Integer> path, int position) {
        if (adjacencyMatrix[path.get(position - 1)][vertex] == 0) {
            return false;
        }

        for (int i = 0; i < position; i++) {
            if (path.get(i) == vertex) {
                return false;
            }
        }

        return true;
    }

    private static boolean findCycle(int[][] adjacencyMatrix, List<Integer> path,
            int position, int vertexCount) {
        if (position == vertexCount) {
            return adjacencyMatrix[path.get(position - 1)][path.get(0)] == 1;
        }

        for (int vertex = 1; vertex < vertexCount; vertex++) {
            if (isSafe(vertex, adjacencyMatrix, path, position)) {
                path.set(position, vertex);
                if (findCycle(adjacencyMatrix, path, position + 1, vertexCount)) {
                    return true;
                }
                path.set(position, -1);
            }
        }

        return false;
    }

    public static List<Integer> hamCycle(int[][] adjacencyMatrix) {
        int vertexCount = adjacencyMatrix.length;
        List<Integer> path = new ArrayList<>();
        for (int i = 0; i < vertexCount; i++) {
            path.add(-1);
        }

        if (vertexCount == 0) {
            return Collections.singletonList(-1);
        }

        path.set(0, 0);
        if (!findCycle(adjacencyMatrix, path, 1, vertexCount)) {
            return Collections.singletonList(-1);
        }
        return path;
    }

    public static void main(String[] args) {
        int[][] adjacencyMatrix = {
            {0, 1, 0, 1, 0},
            {1, 0, 1, 1, 1},
            {0, 1, 0, 0, 1},
            {1, 1, 0, 0, 1},
            {0, 1, 1, 1, 0}
        };

        List<Integer> path = hamCycle(adjacencyMatrix);
        if (path.get(0) == -1) {
            System.out.println("Solution does not exist");
        } else {
            for (int vertex : path) {
                System.out.print(vertex + " -> ");
            }
            System.out.println(path.get(0));
        }
    }
}
