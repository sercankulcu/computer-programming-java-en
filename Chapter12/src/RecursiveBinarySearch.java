// Recursive binary search: the range being searched is halved at every call
// (Slide: Recursive Binary Search: search(a, 38, 0, 7)).
// Expected output: 6 and -1
public class RecursiveBinarySearch {

	static int search(int[] a, int x,
					  int lo, int hi) {
		if (lo > hi) return -1;                       // base case: the range is empty
		int mid = lo + (hi - lo) / 2;
		if (a[mid] == x) return mid;                  // base case: found
		if (a[mid] < x) return search(a, x, mid + 1, hi);
		return search(a, x, lo, mid - 1);
	}

	public static void main(String[] args) {
		int[] a = {2, 5, 8, 12, 16, 23, 38, 56};
		System.out.println(search(a, 38, 0, 7));    // 6
		System.out.println(search(a, 7, 0, a.length - 1));   // -1
	}
}

/* Expected output:
6
-1
*/
