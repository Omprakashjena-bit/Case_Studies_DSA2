public class FoodDeliveryMergeSort {

    void merge(int arr[], int l, int m, int r) {

        int n1 = m - l + 1;
        int n2 = r - m;

        int L[] = new int[n1];
        int R[] = new int[n2];

        for (int i = 0; i < n1; i++)
            L[i] = arr[l + i];

        for (int j = 0; j < n2; j++)
            R[j] = arr[m + 1 + j];

        int i = 0, j = 0;
        int k = l;

        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) {
                arr[k] = L[i];
                i++;
            } else {
                arr[k] = R[j];
                j++;
            }
            k++;
        }

        while (i < n1) {
            arr[k] = L[i];
            i++;
            k++;
        }

        while (j < n2) {
            arr[k] = R[j];
            j++;
            k++;
        }
    }

    void sort(int arr[], int l, int r) {
        if (l < r) {

            int m = (l + r) / 2;

            sort(arr, l, m);
            sort(arr, m + 1, r);

            merge(arr, l, m, r);
        }
    }

    static void printArray(int arr[]) {
        for (int i : arr)
            System.out.print(i + " ");
        System.out.println();
    }

    public static void main(String args[]) {

        int arr[] = {45, 20, 35, 10, 60, 25, 15, 50};

        FoodDeliveryMergeSort ob = new FoodDeliveryMergeSort();

        System.out.println("=====================================");
        System.out.println(" ONLINE FOOD DELIVERY ORDER PROCESSING");
        System.out.println(" USING MERGE SORT");
        System.out.println("=====================================\n");

        System.out.print("Original Delivery Times:\n");
        printArray(arr);

        ob.sort(arr, 0, arr.length - 1);

        System.out.print("\nSorted Delivery Times:\n");
        printArray(arr);

        System.out.println("\nVISUALIZED MERGE SORT PROCESS\n");

        System.out.println("45 20 35 10 60 25 15 50");
        System.out.println("\n           Split\n");

        System.out.println("45 20 35 10      60 25 15 50");
        System.out.println("45 20    35 10   60 25   15 50");
        System.out.println("45 20    35 10   60 25   15 50");

        System.out.println("\nMerge Process:");

        System.out.println("20 45   10 35   25 60   15 50");
        System.out.println("10 20 35 45     15 25 50 60");
        System.out.println("10 15 20 25 35 45 50 60");

        System.out.println("\nTime Complexity:");
        System.out.println("Best Case    : O(n log n)");
        System.out.println("Average Case : O(n log n)");
        System.out.println("Worst Case   : O(n log n)");
        System.out.println("Space Complexity : O(n)");
    }
}