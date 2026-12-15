public class s {
    public void shortestPaths(int cost[][], int v, int dist[], int S[], int n) {
        for (int i = 0; i < n; i++) {
            dist[i] = cost[v][i]; // initially the actual distance from vertex v to other vertices
        }
        // is the cost from v to the vertices
        S[v] = 1; // we set the vertex v as processed.
        dist[v] = 0; // distance to vertex v is 0 as we are finding distance from it to
        // other vertices

        for (int i = 1; i < n - 1; i++) {
            int u = minDist(dist, S, n);
            S[u] = 1;
            // update distance of the unvisited vertices if less via vertex u
            for (int w = 0; w < n; w++) {
                if (cost[u][w] != 0 && cost[u][w] != Integer.MAX_VALUE && S[w] == 0) {
                    if (dist[w] > dist[u] + cost[u][w]) {
                        dist[w] = dist[u] + cost[u][w];
                    }
                }
            }
        }
    }

    public int minDist(int dist[], int S[], int n) {
        int min = Integer.MAX_VALUE;
        int u = -1;
        for (int i = 0; i < n; i++) {
            if (dist[i] < min && S[i] != 1) {
                min = dist[i];
                u = i;
            }
        }
        return u;
    }

    public void displayDist(int dist[], int n) {
        for (int i = 0; i < n; i++) {
            if (dist[i] == Integer.MAX_VALUE) {
                System.out.print("INF");
            } else {
                System.out.print(dist[i] + "\t");
            }
        }
        System.out.println();
    }

    public static void main(String args[]) {
        // defining the graph input as adjacency matrix â€“ which is a 2D array
        // If from a vertex there is no path to another vertex its put a Integer.MAX_VALUE
        int cost[][] = {
                {0, 50, 45, 10, Integer.MAX_VALUE, Integer.MAX_VALUE},
                {Integer.MAX_VALUE, 0, 10, 15, Integer.MAX_VALUE, Integer.MAX_VALUE},
                {Integer.MAX_VALUE, Integer.MAX_VALUE, 0, Integer.MAX_VALUE, 30, Integer.MAX_VALUE},
                {20, Integer.MAX_VALUE, Integer.MAX_VALUE, 0, 15, Integer.MAX_VALUE},
                {Integer.MAX_VALUE, 20, 35, Integer.MAX_VALUE, 0, Integer.MAX_VALUE},
                {Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, 3, 0}
        };
        int dist[] = {0, 0, 0, 0, 0, 0}; // initially distance to every vertex is set to zero
        int S[] = {0, 0, 0, 0, 0, 0}; // keeps track of status of the vertex â€“ processed or not
        int n = 6;
        s d = new s();
        d.shortestPaths(cost, 0, dist, S, n);
        d.displayDist(dist, n);
    }
}