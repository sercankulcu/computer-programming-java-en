// Bubble sort; the array is printed after every pass
// (Slide: Bubble Sort; Practice Question 33: first pass only).
// Expected output: pass 0: [1, 4, 2, 5], pass 1: [1, 2, 4, 5], pass 2: [1, 2, 4, 5]; Question 33: [1, 4, 2, 3, 5].
import java.util.Arrays;

public class BubbleSort {

	public static void main(String[] args) {
		int[] a = {5, 1, 4, 2};
		int n = a.length;
		for (int pass = 0; pass < n - 1; pass++) {
			for (int j = 0; j < n - 1 - pass; j++) {
				if (a[j] > a[j + 1]) {
					int tmp = a[j];
					a[j] = a[j + 1];
					a[j + 1] = tmp;
				}
			}
			System.out.println("pass " + pass + ": " + Arrays.toString(a));
		}

		// Question 33: in the first pass the largest element (5) "bubbles" to the end
		int[] b = {5, 1, 4, 2, 3};
		for (int j = 0; j < b.length - 1; j++) {
			if (b[j] > b[j + 1]) {
				int t = b[j]; b[j] = b[j + 1]; b[j + 1] = t;
			}
		}
		System.out.println(Arrays.toString(b));   // [1, 4, 2, 3, 5]
	}
}

/* Expected output:
pass 0: [1, 4, 2, 5]
pass 1: [1, 2, 4, 5]
pass 2: [1, 2, 4, 5]
[1, 4, 2, 3, 5]
*/
