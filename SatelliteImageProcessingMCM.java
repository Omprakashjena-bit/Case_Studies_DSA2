public class SatelliteImageProcessingMCM {

    static int matrixChainOrder(int p[], int n) {

        int[][] m = new int[n][n];

        for (int i = 1; i < n; i++)
            m[i][i] = 0;

        for (int L = 2; L < n; L++) {

            for (int i = 1; i < n - L + 1; i++) {

                int j = i + L - 1;
                m[i][j] = Integer.MAX_VALUE;

                for (int k = i; k < j; k++) {

                    int q = m[i][k] + m[k + 1][j]
                            + p[i - 1] * p[k] * p[j];

                    if (q < m[i][j])
                        m[i][j] = q;
                }
            }
        }

        System.out.println("\nDYNAMIC PROGRAMMING TABLE\n");

        System.out.println("\tA1\tA2\tA3\tA4");

        for (int i = 1; i < n; i++) {

            System.out.print("A" + i + "\t");

            for (int j = 1; j < n; j++) {

                if (j < i)
                    System.out.print("-\t");
                else
                    System.out.print(m[i][j] + "\t");
            }
            System.out.println();
        }

        return m[1][n - 1];
    }

    public static void main(String args[]) {

        int arr[] = {10, 30, 5, 60, 20};

        int n = arr.length;

        System.out.println("==========================================");
        System.out.println(" SATELLITE IMAGE PROCESSING USING");
        System.out.println(" MATRIX CHAIN MULTIPLICATION");
        System.out.println("==========================================");

        System.out.println("\nMatrix Dimensions:");
        System.out.println("A1 = 10 x 30");
        System.out.println("A2 = 30 x 5");
        System.out.println("A3 = 5 x 60");
        System.out.println("A4 = 60 x 20");

        int cost = matrixChainOrder(arr, n);

        System.out.println("\nMinimum Scalar Multiplications = " + cost);

        System.out.println("\nOptimal Multiplication Order:");
        System.out.println("((A1A2)(A3A4))");

        System.out.println("\nVISUALIZED MATRIX CHAIN\n");

        System.out.println(" A1   A2    A3   A4");
        System.out.println("  |    |     |    |");
        System.out.println(" (A1A2)     (A3A4)");
        System.out.println("      \\     /");
        System.out.println("   ((A1A2)(A3A4))");

        System.out.println("\nTime Complexity:");
        System.out.println("Dynamic Programming : O(n^3)");
        System.out.println("Space Complexity    : O(n^2)");
    }
}