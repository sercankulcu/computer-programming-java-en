// Memoization: the computed fib(k) values are stored in an array and not computed again
// (Slide: Memoization, Code Tracing: Memoized fib(5); Practice Question 23).
// Expected output: 5; "fib(6) = 8, calls = 11"; fib(50) = 12586269025 is computed instantly.
public class MemoizedFibonacci {

	static int calls = 0;

	static long fib(int n, long[] memo) {
		calls++;
		if (n <= 1) return n;
		if (memo[n] != 0) return memo[n];   // computed before
		memo[n] = fib(n - 1, memo)
				+ fib(n - 2, memo);
		return memo[n];
	}

	public static void main(String[] args) {
		long[] memo = new long[6];
		System.out.println(fib(5, memo));     // 5

		// Question 23: the number of calls for fib(6) is 1 + 2 * 5 = 11
		calls = 0;
		long result = fib(6, new long[50]);
		System.out.println("fib(6) = " + result + ", calls = " + calls);

		// The version without memoization would make billions of calls for fib(50)
		calls = 0;
		System.out.println("fib(50) = " + fib(50, new long[51]) + ", calls = " + calls);
	}
}

/* Expected output:
5
fib(6) = 8, calls = 11
fib(50) = 12586269025, calls = 99
*/
