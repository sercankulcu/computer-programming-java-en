/*
 * Bubble sort with early stopping (Algorithms: "Bubble Sort", Study Questions 27 and 29).
 * The array is printed at the end of every pass; the sort stops after a pass with no swap.
 * [5, 1, 4, 2, 8] -> 3 passes, 9 comparisons; [6, 2, 8, 3] -> 3 passes, 6; sorted [1..5] -> 1 pass, 4.
 */
import java.util.Arrays;

public class BubbleSort {

    static void bubbleSort(int[] arr) {
        int n = arr.length;
        int comparisons = 0;
        System.out.println("start: " + Arrays.toString(arr));
        int round = 0;
        boolean swapped;
        do {
            swapped = false;
            for (int j = 0; j <= n - 2 - round; j++) {
                comparisons++;
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
            round = round + 1;
            System.out.println("pass " + round + " -> " + Arrays.toString(arr) + ", swapped = " + swapped);
        } while (swapped);   // until swapped is false
        System.out.println("total " + round + " passes, " + comparisons + " comparisons\n");
    }

    public static void main(String[] args) {
        bubbleSort(new int[] {5, 1, 4, 2, 8});
        bubbleSort(new int[] {6, 2, 8, 3});
        bubbleSort(new int[] {1, 2, 3, 4, 5});
    }
}

/* Expected output:
start: [5, 1, 4, 2, 8]
pass 1 -> [1, 4, 2, 5, 8], swapped = true
pass 2 -> [1, 2, 4, 5, 8], swapped = true
pass 3 -> [1, 2, 4, 5, 8], swapped = false
total 3 passes, 9 comparisons

start: [6, 2, 8, 3]
pass 1 -> [2, 6, 3, 8], swapped = true
pass 2 -> [2, 3, 6, 8], swapped = true
pass 3 -> [2, 3, 6, 8], swapped = false
total 3 passes, 6 comparisons

start: [1, 2, 3, 4, 5]
pass 1 -> [1, 2, 3, 4, 5], swapped = false
total 1 passes, 4 comparisons
*/
