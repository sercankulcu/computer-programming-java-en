// clone() on a 2D array is a shallow copy: the row arrays are shared
// (Slide: Shallow Copy Trap in 2D Arrays).
// Expected output: [[99, 2], [3, 4]] and [[99, 2], [7, 8]]; changing the deep copy does not affect a.
import java.util.Arrays;

public class ShallowCopyTrap {

	public static void main(String[] args) {
		int[][] a = {{1, 2}, {3, 4}};
		int[][] b = a.clone();          // only the outer array was copied
		b[0][0] = 99;                   // shared row: affects a too
		b[1] = new int[]{7, 8};         // b's row reference changed: a is not affected
		System.out.println(Arrays.deepToString(a));   // [[99, 2], [3, 4]]
		System.out.println(Arrays.deepToString(b));   // [[99, 2], [7, 8]]

		// Deep copy: every row is copied separately
		int[][] c = new int[a.length][];
		for (int i = 0; i < a.length; i++)
			c[i] = a[i].clone();
		c[0][0] = 1;
		System.out.println(Arrays.deepToString(a));   // [[99, 2], [3, 4]]
		System.out.println(Arrays.deepToString(c));   // [[1, 2], [3, 4]]
	}
}

/* Expected output:
[[99, 2], [3, 4]]
[[99, 2], [7, 8]]
[[99, 2], [3, 4]]
[[1, 2], [3, 4]]
*/
