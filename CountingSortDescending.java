import java.util.Arrays;

public class CountingSortDescending {
    public static void countingSortDescending(int[] arr) {
        if (arr.length == 0) return;

        // Temukan nilai min dan max untuk menentukan range
        int min = arr[0], max = arr[0];
        for (int v : arr) {
            if (v < min) min = v;
            if (v > max) max = v;
        }
        int range = max - min + 1;

        // Jika range terlalu besar, counting sort menjadi tidak efisien
        // (mengingat penggunaan memori sebesar range)
        int[] count = new int[range];

        // Hitung frekuensi
        for (int v : arr) {
            count[v - min]++;
        }

        // Buat output array descending: iterasi dari max ke min
        int idx = 0;
        for (int i = range - 1; i >= 0; i--) {
            while (count[i] > 0) {
                arr[idx++] = i + min;
                count[i]--;
            }
        }
    }

    public static void main(String[] args) {
        // Data contoh (minimal 8 elemen), semua integer; berisi negatif juga untuk uji offset
        int[] a = {5, 3, 9, 0, 5, 2, 9, 7, 12, 3};

        System.out.print("Sebelum (original): ");
        printArray(a);

        countingSortDescending(a);

        System.out.print("Sesudah (descending): ");
        printArray(a);
    }

    private static void printArray(int[] arr) {
        for (int v : arr) System.out.print(v + " ");
        System.out.println();
    }
}
