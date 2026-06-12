import java.util.*;

public class SmartAmbulanceRouteOptimization {

    static final int V = 6;

    int minDistance(int dist[], boolean visited[]) {
        int min = Integer.MAX_VALUE, minIndex = -1;

        for (int v = 0; v < V; v++) {
            if (!visited[v] && dist[v] <= min) {
                min = dist[v];
                minIndex = v;
            }
        }
        return minIndex;
    }

    void dijkstra(int graph[][], int src) {

        int dist[] = new int[V];
        boolean visited[] = new boolean[V];

        for (int i = 0; i < V; i++) {
            dist[i] = Integer.MAX_VALUE;
            visited[i] = false;
        }

        dist[src] = 0;

        for (int count = 0; count < V - 1; count++) {

            int u = minDistance(dist, visited);
            visited[u] = true;

            for (int v = 0; v < V; v++) {

                if (!visited[v] &&
                    graph[u][v] != 0 &&
                    dist[u] != Integer.MAX_VALUE &&
                    dist[u] + graph[u][v] < dist[v]) {

                    dist[v] = dist[u] + graph[u][v];
                }
            }
        }

        String[] locations = {
                "Ambulance Station",
                "Residential Area",
                "Shopping Complex",
                "School",
                "Hospital",
                "Emergency Zone"
        };

        System.out.println("=========================================");
        System.out.println(" SMART AMBULANCE ROUTE OPTIMIZATION");
        System.out.println(" USING DIJKSTRA'S ALGORITHM");
        System.out.println("=========================================\n");

        System.out.println("Locations:");
        System.out.println("A - Ambulance Station");
        System.out.println("B - Residential Area");
        System.out.println("C - Shopping Complex");
        System.out.println("D - School");
        System.out.println("E - Hospital");
        System.out.println("F - Emergency Zone");

        System.out.println("\nShortest Travel Times:\n");

        char node = 'A';

        for (int i = 0; i < V; i++) {
            System.out.println("A -> " + (char)(node + i)
                    + " = " + dist[i] + " min");
        }

        System.out.println("\nVISUALIZED SHORTEST PATH TREE\n");

        System.out.println("        A");
        System.out.println("       / \\");
        System.out.println("    (4) (2)");
        System.out.println("     /     \\");
        System.out.println("    B       C");
        System.out.println("             |");
        System.out.println("           (3)");
        System.out.println("             |");
        System.out.println("             E");
        System.out.println("             |");
        System.out.println("           (2)");
        System.out.println("             |");
        System.out.println("             F");
        System.out.println("             |");
        System.out.println("           (4)");
        System.out.println("             |");
        System.out.println("             D");

        System.out.println("\nTime Complexity:");
        System.out.println("Graph Representation : O(V^2)");
        System.out.println("Dijkstra Algorithm   : O(V^2)");
        System.out.println("Using Priority Queue : O((V+E) log V)");
    }

    public static void main(String[] args) {

        int graph[][] = {
                {0,4,2,0,0,0},
                {4,0,1,7,0,0},
                {2,1,0,0,3,0},
                {0,7,0,0,4,0},
                {0,0,3,4,0,2},
                {0,0,0,0,2,0}
        };

        SmartAmbulanceRouteOptimization obj =
                new SmartAmbulanceRouteOptimization();

        obj.dijkstra(graph, 0);
    }
}