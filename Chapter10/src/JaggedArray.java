// Jagged array: every row can have a different length; an unassigned row is null
// (Slide: Jagged Array, Common Errors; Practice Question 36).
// Expected output: "1 2 3", triangular printout, "6" and then a caught NullPointerException.
public class JaggedArray {

	public static void main(String[] args) {
		int[][] m = new int[3][];       // only the outer array is created
		m[0] = new int[1];
		m[1] = new int[2];
		m[2] = new int[3];
		for (int i = 0; i < m.length; i++)
			System.out.print(m[i].length + " ");   // 1 2 3
		System.out.println();

		// In the inner loop use m[i].length, not m[0].length
		for (int i = 0; i < m.length; i++) {
			for (int j = 0; j < m[i].length; j++)
				System.out.print((i + j) + " ");
			System.out.println();
		}

		// Question 36: m2[1] was never assigned -> null
		int[][] m2 = new int[3][];
		m2[0] = new int[2];
		m2[2] = new int[4];
		System.out.println(m2[0].length + m2[2].length);   // 6
		try {
			System.out.println(m2[1].length);
		} catch (NullPointerException e) {
			System.out.println("NullPointerException: m2[1] null");
		}
	}
}

/* Expected output:
1 2 3
0
1 2
2 3 4
6
NullPointerException: m2[1] null
*/
