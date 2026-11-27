// Finding the smallest, the largest and the second largest element
// (Slides: Smallest and Largest, Second Largest Element in an Array; Practice Questions 16, 17).
// Expected output: "1 9", "9", "1"; on an all-negative array the faulty start gives 0, the correct one -3.
public class MinMax {

	// Question 16: start with the first element and compare the rest
	static int findMinimum(int[] arr) {
		int minimum = arr[0];
		for (int i = 1; i < arr.length; i++) {
			if (arr[i] < minimum) {
				minimum = arr[i];
			}
		}
		return minimum;
	}

	// Question 17: starting with largest = 0 gives a wrong result if all elements are negative
	static int largestElement(int[] arr) {
		int largest = 0;   // instead of arr[0] (FAULTY start)
		for (int i = 0; i < arr.length; i++)
			if (arr[i] > largest)
				largest = arr[i];
		return largest;
	}

	public static void main(String[] args) {
		int[] nums = {5, 3, 9, 1};
		int min = nums[0], max = nums[0];
		for (int value : nums) {
			if (value < min) min = value;
			if (value > max) max = value;
		}
		System.out.println(min + " " + max);           // 1 9

		// Second largest (the repeated largest 12 is skipped)
		int[] a = {7, 12, 5, 12, 9};
		int largest = Integer.MIN_VALUE;
		int second = Integer.MIN_VALUE;
		for (int x : a) {
			if (x > largest) {
				second = largest;
				largest = x;
			} else if (x > second && x != largest) {
				second = x;
			}
		}
		System.out.println(second);                     // 9

		System.out.println(findMinimum(new int[]{7, 3, 9, 1, 4}));     // 1

		int[] negatives = {-8, -3, -5};
		System.out.println(largestElement(negatives));  // 0 (not in the array!)
		int correct = negatives[0];                     // correct: start with the first element
		for (int x : negatives) if (x > correct) correct = x;
		System.out.println(correct);                    // -3
	}
}

/* Expected output:
1 9
9
1
0
-3
*/
