import java.util.*;

class Edge implements Comparable<Edge> {
    char src, dest;
    int weight;

    Edge(char s, char d, int w) {
        src = s;
        dest = d;
        weight = w;
    }

    public int compareTo(Edge other) {
        return this.weight - other.weight;
    }
}

public class SmartCityFiberKruskal {

    static int[] parent = new int[26];

    static int find(int i) {
        if (parent[i] == i)
            return i;
        return parent[i] = find(parent[i]);
    }

    static void union(int x, int y) {
        int xset = find(x);
        int yset = find(y);
        parent[xset] = yset;
    }

    public static void main(String[] args) {

        Edge[] edges = {
                new Edge('A', 'C', 2),
                new Edge('A', 'B', 4),
                new Edge('C', 'D', 3),
                new Edge('B', 'D', 5),
                new Edge('D', 'E', 4),
                new Edge('E', 'F', 6),
                new Edge('B', 'C', 7)
        };

        Arrays.sort(edges);

        for (int i = 0; i < 26; i++)
            parent[i] = i;

        List<Edge> mst = new ArrayList<>();
        int totalCost = 0;

        for (Edge edge : edges) {

            int x = find(edge.src - 'A');
            int y = find(edge.dest - 'A');

            if (x != y) {
                mst.add(edge);
                totalCost += edge.weight;
                union(x, y);
            }
        }

        System.out.println("======================================");
        System.out.println(" SMART CITY FIBER NETWORK USING KRUSKAL");
        System.out.println("======================================\n");

        System.out.println("Selected MST Connections:\n");

        for (Edge e : mst) {
            System.out.println("Hub " + e.src +
                    " ----- Hub " + e.dest +
                    " : Cost = " + e.weight);
        }

        System.out.println("\nTotal Minimum Installation Cost = "
                + totalCost + " Units");

        System.out.println("\nVISUALIZED MST STRUCTURE\n");

        System.out.println("        A");
        System.out.println("        |");
        System.out.println("      (2)");
        System.out.println("        |");
        System.out.println("        C");
        System.out.println("        |");
        System.out.println("      (3)");
        System.out.println("        |");
        System.out.println("        D");
        System.out.println("       / \\");
        System.out.println("    (4)   (4)");
        System.out.println("     /     \\");
        System.out.println("    E       B");
        System.out.println("    |");
        System.out.println("  (6)");
        System.out.println("    |");
        System.out.println("    F");

        System.out.println("\nTime Complexity:");
        System.out.println("Edge Sorting      : O(E log E)");
        System.out.println("Union-Find Ops    : O(alpha(V))");
        System.out.println("Overall Kruskal   : O(E log E)");
    }
}