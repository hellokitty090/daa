
package quicksort;

public class QuickSort {
    int partition(int[] a, int m, int p) {
        int pivot = a[m];
        int i = m;
        int j = p;

        do {
            do {
                i++;
            } while (i < p && a[i] < pivot);

            do {
                j--;
            } while (j >= m && a[j] > pivot);

            if (i < j) {
                int temp = a[i];
                a[i] = a[j];
                a[j] = temp;
            }
        } while (i < j);

        a[m] = a[j];
        a[j] = pivot;
        return j;
    }

    void quicksort(int[] a, int low, int high) {
        if (low < high) {
            int j = partition(a, low, high + 1);

            System.out.println("Partitioning element Position is: " + j);
            System.out.println("\nLeft Recursive Call - values of : low = " + low
                    + " high = " + (j - 1));

            quicksort(a, low, j - 1);

            System.out.println("\nRight Recursive Call - values of : mid = " + (j + 1)
                    + " high = " + high);

            quicksort(a, j + 1, high);
        }
    }

    void display(int[] a, int n) {
        for (int i = 0; i < n; i++) {
            System.out.print(" \t Element[" + i + "] = " + a[i]);
        }
    }

    public static void main(String[] args) {
        QuickSort qs = new QuickSort();
        int[] elements = {10, 7, 8, 9, 1, 5};

        int n = elements.length;
        System.out.println("\nElements before sorting are:");
        qs.display(elements, n);

        qs.quicksort(elements, 0, n - 1);

        System.out.println("\n\n" + n + " Elements after sorting are:");
        qs.display(elements, n);
        System.out.println();
    }
}