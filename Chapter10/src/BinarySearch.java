// Binary search: halving the range at every step in a sorted array
// (Slides: Binary Search: target = 23, Unsuccessful Search; Practice Question 31).
// Expected output: lo/hi/mid trace lines, 5; -3 (same as Arrays.binarySearch); 2
public class BinarySearch {

	// If not found it returns -(lo + 1) like Arrays.binarySearch; lo is the insertion point
	static int search(int[] a, int x) {
		int lo = 0, hi = a.length - 1;
		while (lo <= hi) {
			int mid = lo + (hi - lo) / 2;
			if (a[mid] == x) return mid;
			if (a[mid] < x) lo = mid + 1; else hi = mid - 1;
		}
		return -(lo + 1);
	}

	public static void main(String[] args) {
		int[] a = {2, 5, 8, 12, 16, 23, 38, 56};
		int target = 23, lo = 0, hi = a.length - 1;
		int result = -1;
		while (lo <= hi) {
			int mid = lo + (hi - lo) / 2;
			System.out.println("lo=" + lo + " hi=" + hi + " mid=" + mid + " a[mid]=" + a[mid]);
			if (a[mid] == target) { result = mid; break; }
			if (a[mid] < target) lo = mid + 1;
			else hi = mid - 1;
		}
		System.out.println(result);                              // 5

		System.out.println(search(new int[]{2, 4, 6, 8}, 5));   // -3

		// Question 31: target = 11
		System.out.println(search(new int[]{3, 8, 11, 15, 20, 27, 31}, 11));   // 2
	}
}

/* Expected output:
lo=0 hi=7 mid=3 a[mid]=12
lo=4 hi=7 mid=5 a[mid]=23
5
-3
2
*/
