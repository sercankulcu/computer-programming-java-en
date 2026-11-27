/*
 * Linear search (Algorithms: "Linear Search", Study Question 21).
 * In {7, 3, 9, 5, 1}: 5 -> 3 (4 comparisons), 4 -> -1 (5 comparisons).
 * In {4, 8, 15, 16, 23, 42}: 16 -> 3 (4 comparisons), 5 -> -1 (6 comparisons).
 */
public class LinearSearch {

    static int comparisons;

    static int search(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            comparisons++;
            if (arr[i] == target) return i;   // stops at the first match
        }
        return -1;
    }

    static void tryIt(int[] arr, int target) {
        comparisons = 0;
        int result = search(arr, target);
        System.out.println("search(arr, " + target + ") -> " + result + " (" + comparisons + " comparisons)");
    }

    public static void main(String[] args) {
        int[] arr = {7, 3, 9, 5, 1};   // not sorted
        tryIt(arr, 5);   // 3
        tryIt(arr, 4);   // -1

        int[] arr2 = {4, 8, 15, 16, 23, 42};
        tryIt(arr2, 16); // 3
        tryIt(arr2, 5);  // -1
    }
}

/* Expected output:
search(arr, 5) -> 3 (4 comparisons)
search(arr, 4) -> -1 (5 comparisons)
search(arr, 16) -> 3 (4 comparisons)
search(arr, 5) -> -1 (6 comparisons)
*/
