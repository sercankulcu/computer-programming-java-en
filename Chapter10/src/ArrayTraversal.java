// Traversing an array with the classic for and the enhanced for (for-each)
// (Slides: Traversal with the Classic for, Enhanced for; Practice Questions 3, 4, 10, 11).
// Expected output: "0: 70" ... lines; for-each 75 93 95 and scores[0] = 70;
// "20 16"; "2.4.5.7.8."; "2 4 6 8"; "[3, 5, 7]"; "18 12 6".
import java.util.Arrays;

public class ArrayTraversal {

	public static void main(String[] args) {
		int[] scores = {70, 88, 90};

		// Classic for: when the index is needed
		for (int i = 0; i < scores.length; i++) {
			System.out.printf("%d: %d%n", i, scores[i]);
		}

		// Enhanced for: score is a copy of the element; assigning to it does not change the array
		for (int score : scores) {
			score = score + 5;
			System.out.println(score);
		}
		System.out.println(scores[0]);              // 70 (unchanged)

		// Question 3: a loop starting at i = 1 skips the first element
		int[] nums = {12, 20, 16};
		for (int i = 1; i < nums.length; i++) {
			System.out.print(nums[i] + " ");        // 20 16
		}
		System.out.println();

		// Question 4: printing elements with a separator
		int[] a = {2, 4, 5, 7, 8};
		for (int i = 0; i < a.length; i++) {
			System.out.print(a[i] + ".");
		}
		System.out.println();                       // 2.4.5.7.8.
		int[] b = {2, 4, 6, 8};
		for (int i = 0; i < b.length; i++) {
			System.out.print(b[i] + " ");
		}
		System.out.println();                       // 2 4 6 8

		// Question 10: assignment in the enhanced for does not change the array
		int[] c = {3, 5, 7};
		for (int x : c) {
			x = x * 2;
		}
		System.out.println(Arrays.toString(c));     // [3, 5, 7]

		// Question 11: backwards, skipping two at a time
		int[] d = {3, 6, 9, 12, 15, 18};
		for (int i = d.length - 1; i >= 0; i -= 2) {
			System.out.print(d[i] + " ");           // 18 12 6
		}
		System.out.println();
	}
}

/* Expected output:
0: 70
1: 88
2: 90
75
93
95
70
20 16
2.4.5.7.8.
2 4 6 8
[3, 5, 7]
18 12 6
*/
