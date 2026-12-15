public class q {
    static int partition(int[] a, int low, int high) {
        int pivot = a[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (a[j] < pivot) {
                i++;

                int temp = a[i];
                a[i] = a[j];
                a[j] = temp;
            }
        }

        int temp = a[i + 1];
        a[i + 1] = a[high];
        a[high] = temp;

        return i + 1;
    }

    void quicksort(int[] a, int low, int high) {
        if (low < high) {
            int j = partition(a, low, high);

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
        q qs = new q();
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