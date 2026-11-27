// Median element: sort, then take the middle element or the average of the two middle elements
// (Practice Questions 24, 25, 26).
// Expected output: 5.5, 5.0; side effect: "[2, 4, 7, 9] 5.5"; faulty "/ 2" gives 3.0, correct 3.5; no side effect with a copy.
import java.util.Arrays;

public class FindMedian {

	static double median(int[] arr) {
		Arrays.sort(arr);                       // side effect: the caller's array gets sorted
		if (arr.length % 2 == 0) {
			int mid1 = arr[arr.length / 2 - 1];
			int mid2 = arr[arr.length / 2];
			return (mid1 + mid2) / 2.0;
		}
		return arr[arr.length / 2];
	}

	// Question 26: writing / 2 instead of / 2.0 does integer division
	static double medianFaulty(int[] arr) {
		Arrays.sort(arr);
		if (arr.length % 2 == 0) {
			int mid1 = arr[arr.length / 2 - 1];
			int mid2 = arr[arr.length / 2];
			return (mid1 + mid2) / 2;           // FAULTY
		}
		return arr[arr.length / 2];
	}

	public static void main(String[] args) {
		System.out.println(median(new int[]{9, 2, 7, 4}));     // 5.5
		System.out.println(median(new int[]{8, 1, 6, 3, 5}));  // 5.0

		// Question 25: the method sorts the array in place, so a changes
		int[] a = {9, 2, 7, 4};
		double m = median(a);
		System.out.println(Arrays.toString(a) + " " + m);      // [2, 4, 7, 9] 5.5

		System.out.println(medianFaulty(new int[]{9, 1, 4, 3}));  // 3.0
		System.out.println(median(new int[]{9, 1, 4, 3}));        // 3.5

		// To avoid the side effect, work on a copy
		int[] b = {9, 2, 7, 4};
		double m2 = median(b.clone());
		System.out.println(Arrays.toString(b) + " " + m2);     // [9, 2, 7, 4] 5.5
	}
}

/* Expected output:
5.5
5.0
[2, 4, 7, 9] 5.5
3.0
3.5
[9, 2, 7, 4] 5.5
*/
