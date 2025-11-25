public class MergeSortDescending {
    // Mengurutkan arr[l..r] secara descending
    public static void mergeSort(int[] arr, int l, int r) {
        if (l >= r) return;
        int m = (l + r) / 2;
        mergeSort(arr, l, m);
        mergeSort(arr, m + 1, r);
        merge(arr, l, m, r);
    }

    // Merge dua subarray: arr[l..m] dan arr[m+1..r] menjadi descending
    private static void merge(int[] arr, int l, int m, int r) {
        int n1 = m - l + 1;
        int n2 = r - m;

        int[] L = new int[n1];
        int[] R = new int[n2];

        System.arraycopy(arr, l, L, 0, n1);
        System.arraycopy(arr, m + 1, R, 0, n2);

        int i = 0, j = 0, k = l;
        // Untuk descending, ambil elemen lebih besar dulu
        while (i < n1 && j < n2) {
            if (L[i] >= R[j]) {
                arr[k++] = L[i++];
            } else {
                arr[k++] = R[j++];
            }
        }
        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];
    }

    public static void main(String[] args) {
        // Contoh data (minimal 8 elemen)
        int[] a = {34, -2, 78, 0, 15, 78, 5, 99, 23, -10};

        System.out.print("Sebelum (original): ");
        printArray(a);

        mergeSort(a, 0, a.length - 1);

        System.out.print("Sesudah (descending): ");
        printArray(a);
    }

    private static void printArray(int[] arr) {
        for (int v : arr) System.out.print(v + " ");
        System.out.println();
    }
}
