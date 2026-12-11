import java.util.Arrays;
import java.util.Comparator;

public class AdvancedSorters {

    // Merge Sort
    public static <K> void mergeSort(K[] S, Comparator<K> comp) {
        int n = S.length;

        // Base case
        if (n < 2) return;

        // Divide the array into two halves
        int mid = n / 2;
        K[] S1 = Arrays.copyOfRange(S, 0, mid);
        K[] S2 = Arrays.copyOfRange(S, mid, n);

        // Recursively sort both halves
        mergeSort(S1, comp);
        mergeSort(S2, comp);

        // Combine the sorted halves
        merge(S, S1, S2, comp);
    }

    private static <K> void merge(K[] S, K[] S1,
                                  K[] S2, Comparator<K> comp) {
        int i = 0;
        int j = 0;
        int k = 0;

        // Compare elements from both halves
        while (i < S1.length && j < S2.length) {
            if (comp.compare(S1[i], S2[j]) <= 0) {
                S[k++] = S1[i++];
            } else {
                S[k++] = S2[j++];
            }
        }

        // Copy remaining elements
        while (i < S1.length) {
            S[k++] = S1[i++];
        }

        while (j < S2.length) {
            S[k++] = S2[j++];
        }
    }

    // Quick Sort
    public static <K> void quickSort(K[] S, Comparator<K> comp) {
        quickSort(S, comp, 0, S.length - 1);
    }

    private static <K> void quickSort(K[] S, Comparator<K> comp,
                                      int a, int b) {

        // Base case
        if (a >= b) return;

        // Find the final pivot position
        int pivotIndex = partition(S, comp, a, b);

        // Recursively sort both sides
        quickSort(S, comp, a, pivotIndex - 1);
        quickSort(S, comp, pivotIndex + 1, b);
    }

    private static <K> int partition(K[] S, Comparator<K> comp,
                                     int a, int b) {

        // Choose the last element as the pivot
        K pivot = S[b];
        int i = a - 1;

        // Move smaller elements to the left
        for (int j = a; j < b; j++) {
            if (comp.compare(S[j], pivot) <= 0) {
                i++;

                K temp = S[i];
                S[i] = S[j];
                S[j] = temp;
            }
        }

        // Move the pivot into its correct position
        K temp = S[i + 1];
        S[i + 1] = S[b];
        S[b] = temp;

        return i + 1;
    }
}