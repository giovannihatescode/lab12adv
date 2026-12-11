import java.util.Arrays;
import java.util.Comparator;
import java.util.Random;

public class AdvancedSortDriver {

    public static void main(String[] args) {

        Comparator<Integer> comp = Comparator.naturalOrder();

        int N = 100;
        Random rand = new Random();

        // Generate 100 random integers
        Integer[] arr1 = new Integer[N];

        for (int i = 0; i < N; i++) {
            arr1[i] = rand.nextInt(100);
        }

        // Create a copy for Quick Sort
        Integer[] arr2 = Arrays.copyOf(arr1, arr1.length);

        System.out.println("--- Test: Random Array (N=100) ---");

        System.out.println("\nOriginal:");
        System.out.println(Arrays.toString(arr1));

        // Test Merge Sort
        AdvancedSorters.mergeSort(arr1, comp);

        System.out.println("\nMerge Sort:");
        System.out.println(Arrays.toString(arr1));

        // Test Quick Sort
        AdvancedSorters.quickSort(arr2, comp);

        System.out.println("\nQuick Sort:");
        System.out.println(Arrays.toString(arr2));

        // Verify that both algorithms produce the same result
        System.out.println("\nResults Match: " +
                           Arrays.equals(arr1, arr2));
    }
}