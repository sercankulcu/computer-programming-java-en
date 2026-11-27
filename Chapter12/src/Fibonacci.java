// Directly recursive Fibonacci and the number of calls; comparison with the loop version
// (Slides: The Fibonacci Problem, Code Tracing: fib(4), Overflow and Edge Cases; Practice Questions 19, 21, 22).
// Expected output: 3; "0 1 1 2 3 5 8 13"; 2; fib(5) = 5 and 15 calls; 177, 21891, 2692537 calls for n = 10, 20, 30.
public class Fibonacci {

	static long calls = 0;

	static long fib(int n) {
		calls++;
		if (n <= 1) return n;                  // two base cases: fib(0) = 0, fib(1) = 1
		return fib(n - 1) + fib(n - 2);        // the same subproblems are solved again and again
	}

	static long fibLoop(int n) {
		long previous = 0, current = 1;
		if (n == 0) return 0;
		for (int i = 2; i <= n; i++) {
			long next = previous + current;
			previous = current;
			current = next;
		}
		return current;
	}

	public static void main(String[] args) {
		System.out.println(fib(4));                 // 3

		for (int i = 0; i <= 7; i++)                // Question 19
			System.out.print(fib(i) + " ");
		System.out.println();                       // 0 1 1 2 3 5 8 13

		System.out.println(fib(3));                 // 2 (Question 21)

		calls = 0;
		long f5 = fib(5);
		System.out.println("fib(5) = " + f5 + ", calls = " + calls);   // 5, 15 (Question 22)

		int[] values = {10, 20, 30};
		for (int n : values) {
			calls = 0;
			long result = fib(n);
			System.out.println("n = " + n + ": fib = " + result + ", calls = " + calls
					+ ", fibLoop = " + fibLoop(n));
		}
	}
}

/* Expected output:
3
0 1 1 2 3 5 8 13
2
fib(5) = 5, calls = 15
n = 10: fib = 55, calls = 177, fibLoop = 55
n = 20: fib = 6765, calls = 21891, fibLoop = 6765
n = 30: fib = 832040, calls = 2692537, fibLoop = 832040
*/
