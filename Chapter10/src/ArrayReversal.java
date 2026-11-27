// Reversing an array with two pointers, a faulty full swap and a one-position right rotation
// (Slides: Reversing an Array (two pointers); Practice Questions 28, 29).
// Expected output: "[5, 4, 3, 2, 1]", Question 28: "[1, 2, 3, 4]", Question 29: "[4, 1, 2, 3]".
import java.util.Arrays;

public class ArrayReversal {

	public static void main(String[] args) {
		int[] arr = {1, 2, 3, 4, 5};
		int left = 0, right = arr.length - 1;
		while (left < right) {
			int tmp = arr[left];
			arr[left] = arr[right];
			arr[right] = tmp;
			left++;
			right--;
		}
		System.out.println(Arrays.toString(arr));      // [5, 4, 3, 2, 1]

		// Question 28: if the loop walks the whole array every pair is swapped twice -> the array is unchanged
		int[] a = {1, 2, 3, 4};
		for (int i = 0; i < a.length; i++) {           // correct: i < a.length / 2
			int t = a[i];
			a[i] = a[a.length - 1 - i];
			a[a.length - 1 - i] = t;
		}
		System.out.println(Arrays.toString(a));        // [1, 2, 3, 4]

		// Question 29: rotate one position to the right (shift from right to left)
		int[] b = {1, 2, 3, 4};
		int last = b[b.length - 1];
		for (int i = b.length - 1; i > 0; i--) {
			b[i] = b[i - 1];
		}
		b[0] = last;
		System.out.println(Arrays.toString(b));        // [4, 1, 2, 3]
	}
}

/* Expected output:
[5, 4, 3, 2, 1]
[1, 2, 3, 4]
[4, 1, 2, 3]
*/
