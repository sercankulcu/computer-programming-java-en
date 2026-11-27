// Selecting and changing elements by a condition, index read/write tracing questions
// (Practice Questions 6, 7, 12-15, 21, 22, 23).
// Expected output: "160 89", "230"; "[0, 3, 1, 3]"; "12 20 12 14 16"; "12 21 12"; "8"; "3 9"; 25 29 21;
// "40 45 32 12 20 19 24 5 9 13"; "60 30 48 18 30 19 36 5 6 13".
import java.util.Arrays;

public class ConditionalOperations {

	// Question 21: those between 20 and 30 (bounds excluded)
	static void print(int[] arr) {
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] > 20 && arr[i] < 30) {
				System.out.println(arr[i]);
			}
		}
	}

	public static void main(String[] args) {
		// Question 6: reading and writing
		int[] p = {70, 85, 90};
		p[1] = p[0] + p[2];
		p[2]--;
		int last = p[p.length - 1];
		System.out.println(p[1] + " " + last);     // 160 89
		System.out.println(p[0] + p[1]);           // 230

		// Question 7: arr[i] = arr[arr[i]]; later steps read the updated values
		int[] arr = {0, 2, 3, 1};
		for (int i = 0; i < arr.length; i++) {
			arr[i] = arr[arr[i]];
		}
		System.out.println(Arrays.toString(arr));  // [0, 3, 1, 3]

		// Questions 12-15: two conditions with &&
		int[] nums = {12, 7, 3, 21, 1, 5, 8, 9, 20, 13, 12, 14, 16};
		for (int i = 0; i < nums.length; i++)
			if (nums[i] > 10 && nums[i] % 2 == 0) System.out.print(nums[i] + " ");
		System.out.println();                      // 12 20 12 14 16
		for (int i = 0; i < nums.length; i++)
			if (nums[i] > 10 && nums[i] % 3 == 0) System.out.print(nums[i] + " ");
		System.out.println();                      // 12 21 12
		for (int i = 0; i < nums.length; i++)
			if (nums[i] < 10 && nums[i] % 2 == 0) System.out.print(nums[i] + " ");
		System.out.println();                      // 8
		for (int i = 0; i < nums.length; i++)
			if (nums[i] < 10 && nums[i] % 3 == 0) System.out.print(nums[i] + " ");
		System.out.println();                      // 3 9

		print(new int[]{20, 25, 31, 29, 30, 21});  // 25 29 21 (one per line)

		// Question 22: % 2 is checked first; 6 and 12 are even so they get *2
		int[] d1 = {20, 15, 16, 6, 10, 19, 12, 5, 3, 13};
		for (int i = 0; i < d1.length; i++) {
			if (d1[i] % 2 == 0) {
				d1[i] *= 2;
			}
			else if (d1[i] % 3 == 0) {
				d1[i] *= 3;
			}
		}
		for (int i = 0; i < d1.length; i++)
			System.out.print(d1[i] + " ");
		System.out.println();

		// Question 23: when the branches swap places
		int[] d2 = {20, 15, 16, 6, 10, 19, 12, 5, 3, 13};
		for (int i = 0; i < d2.length; i++) {
			if (d2[i] % 2 == 0) {
				d2[i] *= 3;
			}
			else if (d2[i] % 3 == 0) {
				d2[i] *= 2;
			}
		}
		for (int i = 0; i < d2.length; i++)
			System.out.print(d2[i] + " ");
		System.out.println();
	}
}

/* Expected output:
160 89
230
[0, 3, 1, 3]
12 20 12 14 16
12 21 12
8
3 9
25
29
21
40 45 32 12 20 19 24 5 9 13
60 30 48 18 30 19 36 5 6 13
*/
