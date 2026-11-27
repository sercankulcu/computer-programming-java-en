/*
 * Selection sort (Algorithms: "Selection Sort", Study Questions 26 and 29).
 * After every pass the array and minIdx are printed; the number of comparisons is always n(n-1)/2.
 * [29, 10, 14, 37, 13] -> 10 comparisons; [6, 2, 8, 3] -> 6; sorted [1..5] -> again 10.
 */
import java.util.Arrays;

public class SelectionSort {

    static void selectionSort(int[] arr) {
        int n = arr.length;
        int comparisons = 0;
        System.out.println("start: " + Arrays.toString(arr));
        for (int i = 0; i <= n - 2; i++) {
            int minIdx = i;
            for (int j = i + 1; j <= n - 1; j++) {
                comparisons++;
                if (arr[j] < arr[minIdx]) minIdx = j;
            }
            // swap arr[i] and arr[minIdx]
            int temp = arr[i];
            arr[i] = arr[minIdx];
            arr[minIdx] = temp;
            System.out.println("i = " + i + ", minIdx = " + minIdx + " -> " + Arrays.toString(arr));
        }
        System.out.println("total " + comparisons + " comparisons\n");
    }

    public static void main(String[] args) {
        selectionSort(new int[] {29, 10, 14, 37, 13});
        selectionSort(new int[] {6, 2, 8, 3});
        selectionSort(new int[] {1, 2, 3, 4, 5});
    }
}

/* Expected output:
start: [29, 10, 14, 37, 13]
i = 0, minIdx = 1 -> [10, 29, 14, 37, 13]
i = 1, minIdx = 4 -> [10, 13, 14, 37, 29]
i = 2, minIdx = 2 -> [10, 13, 14, 37, 29]
i = 3, minIdx = 4 -> [10, 13, 14, 29, 37]
total 10 comparisons

start: [6, 2, 8, 3]
i = 0, minIdx = 1 -> [2, 6, 8, 3]
i = 1, minIdx = 3 -> [2, 3, 8, 6]
i = 2, minIdx = 3 -> [2, 3, 6, 8]
total 6 comparisons

start: [1, 2, 3, 4, 5]
i = 0, minIdx = 0 -> [1, 2, 3, 4, 5]
i = 1, minIdx = 1 -> [1, 2, 3, 4, 5]
i = 2, minIdx = 2 -> [1, 2, 3, 4, 5]
i = 3, minIdx = 3 -> [1, 2, 3, 4, 5]
total 10 comparisons
*/
