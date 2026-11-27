// Out-of-bounds index error: i <= a.length runs one round too many
// (Slides: Out-of-Bounds Error, Code Tracing: One Round Too Many (<=); Practice Question 5).
// Expected output: prints 4 8 6, then ArrayIndexOutOfBoundsException is caught; the correct loop prints 4 8 6.
public class OutOfBoundsError {

	public static void main(String[] args) {
		int[] a = {4, 8, 6};
		try {
			for (int i = 0; i <= a.length; i++) {   // FAULTY: in the last round <= reaches a[3]
				System.out.println(a[i]);
			}
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("Error: " + e.getMessage());   // Index 3 out of bounds for length 3
		}

		// Correct: i < a.length
		for (int i = 0; i < a.length; i++)
			System.out.print(a[i] + " ");
		System.out.println();

		// Question 5: the same error; first 1 2 3 4 5 is printed, then the exception
		int arr[] = {1, 2, 3, 4, 5};
		try {
			for (int i = 0; i <= arr.length; ++i)
				System.out.print(arr[i] + " ");
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println();
			System.out.println("Error: " + e.getMessage());   // Index 5 out of bounds for length 5
		}

		// A negative index is invalid too
		try {
			System.out.println(a[-1]);
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("Error: " + e.getMessage());   // Index -1 out of bounds for length 3
		}
	}
}

/* Expected output:
4
8
6
Error: Index 3 out of bounds for length 3
4 8 6
1 2 3 4 5
Error: Index 5 out of bounds for length 5
Error: Index -1 out of bounds for length 3
*/
