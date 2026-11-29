import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class GraphColoring {
    private static boolean colorVertices(int vertex, int[] colors, int colorCount,
            List<List<Integer>> adjacencyList) {
        if (vertex == colors.length) {
            return true;
        }

        for (int color = 0; color < colorCount; color++) {
            boolean safe = true;
            for (int neighbor : adjacencyList.get(vertex)) {
                if (neighbor == vertex || colors[neighbor] == color) {
                    safe = false;
                    break;
                }
            }

            if (safe) {
                colors[vertex] = color;
                if (colorVertices(vertex + 1, colors, colorCount, adjacencyList)) {
                    return true;
                }
                colors[vertex] = -1;
            }
        }

        return false;
    }

    public static boolean graphColoring(int vertexCount, int[][] edges, int colorCount) {
        if (vertexCount < 0 || colorCount < 0) {
            throw new IllegalArgumentException("Vertex and color counts cannot be negative");
        }

        List<List<Integer>> adjacencyList = new ArrayList<>();
        for (int i = 0; i < vertexCount; i++) {
            adjacencyList.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            if (edge.length != 2 || edge[0] < 0 || edge[0] >= vertexCount
                    || edge[1] < 0 || edge[1] >= vertexCount) {
                throw new IllegalArgumentException("Each edge must connect two valid vertices");
            }
            adjacencyList.get(edge[0]).add(edge[1]);
            adjacencyList.get(edge[1]).add(edge[0]);
        }

        int[] colors = new int[vertexCount];
        Arrays.fill(colors, -1);
        return colorVertices(0, colors, colorCount, adjacencyList);
    }

    public static void main(String[] args) {
        int vertexCount = 4;
        int[][] edges = {{0, 1}, {0, 2}, {0, 3}, {1, 3}, {2, 3}};
        int colorCount = 3;

        System.out.println(graphColoring(vertexCount, edges, colorCount));
    }
}
