class SegmentTree {
    int[] tree;
    int n;

    SegmentTree(int[] arr) {
        n = arr.length;
        tree = new int[4 * n];
        build(arr, 0, 0, n - 1);
    }

    void build(int[] arr, int node, int start, int end) {
        if (start == end) {
            tree[node] = arr[start];
        } else {
            int mid = (start + end) / 2;

            build(arr, 2 * node + 1, start, mid);
            build(arr, 2 * node + 2, mid + 1, end);

            tree[node] = tree[2 * node + 1] + tree[2 * node + 2];
        }
    }

    int query(int left, int right) {
        return query(0, 0, n - 1, left, right);
    }

    int query(int node, int start, int end, int left, int right) {

        if (right < start || left > end)
            return 0;

        if (left <= start && end <= right)
            return tree[node];

        int mid = (start + end) / 2;

        int p1 = query(2 * node + 1, start, mid, left, right);
        int p2 = query(2 * node + 2, mid + 1, end, left, right);

        return p1 + p2;
    }

    void update(int index, int value) {
        update(0, 0, n - 1, index, value);
    }

    void update(int node, int start, int end, int index, int value) {

        if (start == end) {
            tree[node] = value;
        } else {
            int mid = (start + end) / 2;

            if (index <= mid)
                update(2 * node + 1, start, mid, index, value);
            else
                update(2 * node + 2, mid + 1, end, index, value);

            tree[node] = tree[2 * node + 1] + tree[2 * node + 2];
        }
    }
}

public class SmartCityWaterMonitoring {

    public static void main(String[] args) {

        int[] water = {1400, 1700, 2000, 1300, 2200, 1700, 1500, 1800};

        SegmentTree st = new SegmentTree(water);

        System.out.println("Smart City Water Consumption Monitoring");
        System.out.println("---------------------------------------");

        System.out.println("\nInitial Water Data:");
        for (int i = 0; i < water.length; i++) {
            System.out.println("City " + i + " : " + water[i] + " liters");
        }

        System.out.println("\nQuery 1: Water Usage from City(0-7)");
        System.out.println("Result = " + st.query(0, 7));

        System.out.println("\nQuery 2: Water Usage from City(2-6)");
        System.out.println("Result = " + st.query(2, 6));

        System.out.println("\nQuery 3: Water Usage from City(3-5)");
        System.out.println("Result = " + st.query(3, 5));

        System.out.println("\nQuery 4: Water Usage from City(1-4)");
        System.out.println("Result = " + st.query(1, 4));

        System.out.println("\nPoint Update Operation");
        System.out.println("Old Data at index 4 = 2200");
        System.out.println("New Data at index 4 = 2700");

        st.update(4, 2700);

        System.out.println("\nAfter Update:");

        System.out.println("Query (0-7) = " + st.query(0, 7));
        System.out.println("Query (2-6) = " + st.query(2, 6));
        System.out.println("Query (3-5) = " + st.query(3, 5));
        System.out.println("Query (1-4) = " + st.query(1, 4));

        System.out.println("\nTime Complexity:");
        System.out.println("Build Segment Tree : O(n)");
        System.out.println("Range Sum Query    : O(log n)");
        System.out.println("Point Update       : O(log n)");
    }
}