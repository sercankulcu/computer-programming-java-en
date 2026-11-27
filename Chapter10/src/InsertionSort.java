// Insertion sort; the array is printed after every round
// (Slide: Insertion Sort).
// Expected output: i=1: [3, 4, 5, 1], i=2: [3, 4, 5, 1], i=3: [1, 3, 4, 5]
import java.util.Arrays;

public class InsertionSort {

	public static void main(String[] args) {
		int[] a = {4, 3, 5, 1};
		for (int i = 1; i < a.length; i++) {
			int key = a[i];
			int j = i - 1;
			while (j >= 0 && a[j] > key) {   // shift the larger ones one place right
				a[j + 1] = a[j];
				j--;
			}
			a[j + 1] = key;                  // put the key into the gap
			System.out.println("i=" + i + ": " + Arrays.toString(a));
		}
	}
}

/* Expected output:
i=1: [3, 4, 5, 1]
i=2: [3, 4, 5, 1]
i=3: [1, 3, 4, 5]
*/
