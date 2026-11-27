/*
 * Binary search, printing lo / hi / mid in every round (Algorithms: "Binary Search",
 * Study Questions 22, 23, 24). 34 -> 7 (3 rounds), 19 -> -1 (3 rounds), 27 -> 5 (2 rounds),
 * 4 -> -1 (3 rounds). In the unsorted {7, 3, 9, 5, 1} the 5 is not found (-1).
 */
public class BinarySearch {

    static int binarySearch(int[] arr, int target) {
        int lo = 0, hi = arr.length - 1;
        int round = 0;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;   // same as (lo + hi) / 2, but cannot overflow
            round++;
            System.out.println("  round " + round + ": lo = " + lo + ", hi = " + hi
                    + ", mid = " + mid + ", arr[mid] = " + arr[mid]);
            if (arr[mid] == target) return mid;
            if (arr[mid] < target) lo = mid + 1;
            else hi = mid - 1;
        }
        System.out.println("  lo = " + lo + ", hi = " + hi + ": the range is empty");
        return -1;
    }

    static void tryIt(int[] arr, int target) {
        System.out.println("target = " + target);
        System.out.println("result: " + binarySearch(arr, target));
    }

    public static void main(String[] args) {
        int[] arr = {3, 8, 12, 17, 21, 25, 30, 34, 40};
        tryIt(arr, 34);    // 7

        int[] arr2 = {3, 8, 12, 17, 21, 25, 30, 40};
        tryIt(arr2, 19);   // -1

        int[] arr3 = {2, 5, 9, 14, 20, 27, 33};
        tryIt(arr3, 27);   // 5
        tryIt(arr3, 4);    // -1

        // Question 24: binary search is safe only on sorted data
        int[] unsorted = {7, 3, 9, 5, 1};
        tryIt(unsorted, 5);  // -1 (although 5 is in the array)
    }
}

/* Expected output:
target = 34
  round 1: lo = 0, hi = 8, mid = 4, arr[mid] = 21
  round 2: lo = 5, hi = 8, mid = 6, arr[mid] = 30
  round 3: lo = 7, hi = 8, mid = 7, arr[mid] = 34
result: 7
target = 19
  round 1: lo = 0, hi = 7, mid = 3, arr[mid] = 17
  round 2: lo = 4, hi = 7, mid = 5, arr[mid] = 25
  round 3: lo = 4, hi = 4, mid = 4, arr[mid] = 21
  lo = 4, hi = 3: the range is empty
result: -1
target = 27
  round 1: lo = 0, hi = 6, mid = 3, arr[mid] = 14
  round 2: lo = 4, hi = 6, mid = 5, arr[mid] = 27
result: 5
target = 4
  round 1: lo = 0, hi = 6, mid = 3, arr[mid] = 14
  round 2: lo = 0, hi = 2, mid = 1, arr[mid] = 5
  round 3: lo = 0, hi = 0, mid = 0, arr[mid] = 2
  lo = 1, hi = 0: the range is empty
result: -1
target = 5
  round 1: lo = 0, hi = 4, mid = 2, arr[mid] = 9
  round 2: lo = 0, hi = 1, mid = 0, arr[mid] = 7
  lo = 0, hi = -1: the range is empty
result: -1
*/
