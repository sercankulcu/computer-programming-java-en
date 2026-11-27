// Creating arrays, reading/writing elements and default values
// (Slides: Array Creation, Code Tracing: Array Creation, Reading and Writing Elements; Practice Question 2).
// Expected output: "5 3 10", "4 3", "70 90", "0 0.0 false null", "7".
public class ArrayCreation {

	public static void main(String[] args) {
		// Three ways to create
		int[] nums = new int[5];                    // 5 elements, all 0
		String[] names = {"Ada", "Can", "Ece"};     // initializer list
		double[] readings;                          // only a reference variable
		readings = new double[10];                  // the array is created now
		System.out.println(nums.length + " " + names.length + " " + readings.length); // 5 3 10

		// Code tracing: array creation
		nums = new int[4];
		nums[0] = 7;
		nums[3] = 2;
		System.out.println(nums.length + " "
				+ names.length);                    // 4 3

		// Reading and writing elements
		int[] scores = {70, 85, 90};
		int first = scores[0];
		scores[1] = 88;
		int last = scores[scores.length - 1];
		System.out.println(first + " " + last);     // 70 90

		// Question 2: default values (0, 0.0, false, null)
		int[] a = new int[3];
		double[] d = new double[2];
		boolean[] b = new boolean[2];
		String[] s = new String[2];
		System.out.println(a[1] + " " + d[0] + " " + b[1] + " " + s[0]); // 0 0.0 false null
		System.out.println(a.length + d.length + s.length);               // 3 + 2 + 2 = 7
	}
}

/* Expected output:
5 3 10
4 3
70 90
0 0.0 false null
7
*/
