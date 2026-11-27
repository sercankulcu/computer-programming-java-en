// java.util.Arrays helpers: toString, deepToString, fill, equals, copyOf, sort, binarySearch
// (Slides: Arrays Helpers, Sorting and Binary Search; Practice Question 32).
// Expected output: the table values from the slides; after sort [1, 2, 5, 7, 9], binarySearch(a, 7) = 3; not found 7 -> -4.
import java.util.Arrays;

public class ArraysHelpers {

	public static void main(String[] args) {
		int[] a = {5, 2, 9}, r = {10, 20, 30, 40, 50}, p = {1, 2, 3}, q = {1, 2, 3}, f = new int[4];
		int[][] m = {{1, 2}, {3, 4}};

		System.out.println(Arrays.toString(a));        // [5, 2, 9]
		System.out.println(Arrays.deepToString(m));    // [[1, 2], [3, 4]]
		System.out.println(Arrays.toString(m));        // [[I@... (addresses of the row arrays)
		Arrays.fill(f, 7);
		System.out.println(Arrays.toString(f));        // [7, 7, 7, 7]
		System.out.println((p == q) + " / " + p.equals(q));  // false / false (reference comparison)
		System.out.println(Arrays.equals(p, q));       // true (contents)
		System.out.println(Arrays.deepEquals(m, new int[][]{{1, 2}, {3, 4}}));  // true (for 2D)

		System.out.println(Arrays.toString(Arrays.copyOf(a, 5)));         // [5, 2, 9, 0, 0]
		System.out.println(Arrays.toString(Arrays.copyOf(a, 2)));         // [5, 2]
		System.out.println(Arrays.toString(Arrays.copyOfRange(r, 1, 4))); // [20, 30, 40]

		// Sorting and binary search (binarySearch works correctly only on a sorted array)
		int[] s = {5, 2, 9, 1, 7};
		Arrays.sort(s);                                // sorts in place
		System.out.println(Arrays.toString(s));        // [1, 2, 5, 7, 9]
		System.out.println(Arrays.binarySearch(s, 7)); // 3

		// Question 32: if not found, -(insertion point) - 1
		System.out.println(Arrays.binarySearch(new int[]{2, 4, 6, 8}, 7));   // -4
		System.out.println(Arrays.binarySearch(new int[]{2, 4, 6, 8}, 5));   // -3
	}
}

/* Expected output:
[5, 2, 9]
[[1, 2], [3, 4]]
[[I@28a418fc, [I@5305068a]
[7, 7, 7, 7]
false / false
true
true
[5, 2, 9, 0, 0]
[5, 2]
[20, 30, 40]
[1, 2, 5, 7, 9]
3
-4
-3
*/
