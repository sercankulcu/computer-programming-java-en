// Two-dimensional array (matrix): access, row-by-row traversal, row sums
// (Slides: Two-Dimensional Array, Row-by-Row Traversal of a Matrix; Practice Questions 34, 35).
// Expected output: 6; "1 2 3" / "4 5 6"; "2 3", "8", "[30, 5, 6]"; "6 15".
import java.util.Arrays;

public class TwoDimensionalArray {

	public static void main(String[] args) {
		int[][] matrix = {
			{1, 2, 3},
			{4, 5, 6}
		};
		int value = matrix[1][2];
		System.out.println(value);                 // 6

		for (int i = 0; i < matrix.length; i++) {          // rows
			for (int j = 0; j < matrix[i].length; j++) {   // columns
				System.out.print(matrix[i][j] + " ");
			}
			System.out.println();
		}

		// Question 34: row, column and cell
		int[][] m = {
			{1, 2, 3},
			{4, 5, 6}
		};
		System.out.println(m.length + " " + m[0].length);  // 2 3
		System.out.println(m[1][2] + m[0][1]);             // 8
		m[1][0] = m[0][2] * 10;
		System.out.println(Arrays.toString(m[1]));         // [30, 5, 6]

		// Question 35: row sums
		int[][] k = {{1, 2, 3}, {4, 5, 6}};
		for (int i = 0; i < k.length; i++) {
			int total = 0;
			for (int j = 0; j < k[i].length; j++) {
				total += k[i][j];
			}
			System.out.print(total + " ");                 // 6 15
		}
		System.out.println();
	}
}

/* Expected output:
6
1 2 3
4 5 6
2 3
8
[30, 5, 6]
6 15
*/
