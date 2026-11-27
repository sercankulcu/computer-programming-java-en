// Sum from 1 to n with recursion; an indented call/return trace by depth
// (Slide: Sum from 1 to n: sum(3), Debugging; Practice Question 18).
// Expected output: 6; "15 1 0"; called/returned lines for sum(2) (0, 1, 3).
public class SumToN {

	static int sum(int n) {
		if (n <= 0) return 0;          // base case (negatives end up here too)
		return n + sum(n - 1);
	}

	// Debugging: prints the call and the return indented by the depth
	static int sumTrace(int n, int depth) {
		String indent = "  ".repeat(depth);
		System.out.println(depth + " " + indent + "sum(" + n + ") called");
		int result = (n <= 0) ? 0 : n + sumTrace(n - 1, depth + 1);
		System.out.println(depth + " " + indent + "sum(" + n + ") returned " + result);
		return result;
	}

	public static void main(String[] args) {
		System.out.println(sum(3));                                         // 6
		System.out.println(sum(5) + " " + sum(1) + " " + sum(-2));          // 15 1 0
		sumTrace(2, 0);
	}
}

/* Expected output:
6
15 1 0
0 sum(2) called
1   sum(1) called
2     sum(0) called
2     sum(0) returned 0
1   sum(1) returned 1
0 sum(2) returned 3
*/
