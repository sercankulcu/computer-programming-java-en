// Matrix transpose and 2x2 matrix multiplication
// (Slides: Matrix Transpose, Matrix Multiplication (2x2)).
// Expected output: [[1, 4], [2, 5], [3, 6]] and [[19, 22], [43, 50]]
import java.util.Arrays;

public class MatrixOperations {

	public static void main(String[] args) {
		int[][] matrix = {{1, 2, 3}, {4, 5, 6}};
		int rows = matrix.length;
		int cols = matrix[0].length;
		int[][] t = new int[cols][rows];
		for (int i = 0; i < rows; i++)
			for (int j = 0; j < cols; j++)
				t[j][i] = matrix[i][j];
		System.out.println(Arrays.deepToString(t));   // [[1, 4], [2, 5], [3, 6]]

		int[][] A = {{1, 2}, {3, 4}};
		int[][] B = {{5, 6}, {7, 8}};
		int[][] C = new int[2][2];
		for (int i = 0; i < 2; i++)
			for (int j = 0; j < 2; j++)
				for (int k = 0; k < 2; k++)
					C[i][j] += A[i][k] * B[k][j];
		System.out.println(Arrays.deepToString(C));   // [[19, 22], [43, 50]]
	}
}

/* Expected output:
[[1, 4], [2, 5], [3, 6]]
[[19, 22], [43, 50]]
*/
