/*
 * Insertion sort (Algorithms: "Insertion Sort", Study Questions 28 and 29).
 * For each i the key and the array are printed; the arr[j] > key comparisons are counted.
 * [4, 3, 5, 1] -> 5 comparisons; [6, 2, 8, 3] -> 5; sorted [1..5] -> 4.
 */
import java.util.Arrays;

public class InsertionSort {

    static int comparisons;   // number of arr[j] > key comparisons

    // Makes the comparison and counts it
    static boolean isGreater(int value, int key) {
        comparisons++;
        return value > key;
    }

    static void insertionSort(int[] arr) {
        int n = arr.length;
        comparisons = 0;
        System.out.println("start: " + Arrays.toString(arr));
        for (int i = 1; i <= n - 1; i++) {
            int key = arr[i];
            int j = i - 1;
            // when j >= 0 is false, arr[j] is never read (short circuit)
            while (j >= 0 && isGreater(arr[j], key)) {
                arr[j + 1] = arr[j];   // the larger element moves one place right
                j = j - 1;
            }
            arr[j + 1] = key;          // the key goes into the gap that opened
            System.out.println("i = " + i + ", key = " + key + " -> " + Arrays.toString(arr));
        }
        System.out.println("total " + comparisons + " comparisons\n");
    }

    public static void main(String[] args) {
        insertionSort(new int[] {4, 3, 5, 1});
        insertionSort(new int[] {6, 2, 8, 3});
        insertionSort(new int[] {1, 2, 3, 4, 5});
    }
}

/* Expected output:
start: [4, 3, 5, 1]
i = 1, key = 3 -> [3, 4, 5, 1]
i = 2, key = 5 -> [3, 4, 5, 1]
i = 3, key = 1 -> [1, 3, 4, 5]
total 5 comparisons

start: [6, 2, 8, 3]
i = 1, key = 2 -> [2, 6, 8, 3]
i = 2, key = 8 -> [2, 6, 8, 3]
i = 3, key = 3 -> [2, 3, 6, 8]
total 5 comparisons

start: [1, 2, 3, 4, 5]
i = 1, key = 2 -> [1, 2, 3, 4, 5]
i = 2, key = 3 -> [1, 2, 3, 4, 5]
i = 3, key = 4 -> [1, 2, 3, 4, 5]
i = 4, key = 5 -> [1, 2, 3, 4, 5]
total 4 comparisons
*/
