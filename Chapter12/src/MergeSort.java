// Divide and conquer: merge sort
// (Slide: Divide and Conquer: Merge Sort).
// Expected output: [38, 27, 43, 3, 9, 82, 10] -> [3, 9, 10, 27, 38, 43, 82]
import java.util.Arrays;

public class MergeSort {

	static void mergeSort(int[] a, int lo, int hi) {
		if (lo >= hi) return;                 // base case: 0 or 1 element
		int mid = (lo + hi) / 2;
		mergeSort(a, lo, mid);                // sort the left half
		mergeSort(a, mid + 1, hi);            // sort the right half
		int[] t = new int[hi - lo + 1];       // merge the two sorted halves
		int i = lo, j = mid + 1, k = 0;
		while (i <= mid && j <= hi)
			t[k++] = a[i] <= a[j] ? a[i++] : a[j++];
		while (i <= mid) t[k++] = a[i++];
		while (j <= hi) t[k++] = a[j++];
		System.arraycopy(t, 0, a, lo, t.length);
	}

	public static void main(String[] args) {
		int[] a = {38, 27, 43, 3, 9, 82, 10};
		System.out.println(Arrays.toString(a));
		mergeSort(a, 0, a.length - 1);
		System.out.println(Arrays.toString(a));
	}
}

/* Expected output:
[38, 27, 43, 3, 9, 82, 10]
[3, 9, 10, 27, 38, 43, 82]
*/
