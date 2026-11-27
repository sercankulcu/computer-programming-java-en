// Recursive and loop-based factorial; base case, negative input, call/return order and long overflow
// (Slides: Recursive Factorial, Code Tracing: factorial(4), Loop-Based Factorial, Overflow and Edge Cases;
//  Practice Questions 3, 5, 6).
// Expected output: 24, 24, 120; "g3 g2 g1 d2 d3 6"; 2432902008176640000 and -4249290049419214848; Question 3: 120, message, 1.
public class Factorial {

	static long factorial(int n) {
		if (n < 0)
			throw new IllegalArgumentException();
		if (n <= 1) return 1;                 // base case
		return n * factorial(n - 1);          // recursive step: the problem gets smaller
	}

	static long factorialLoop(int n) {
		long result = 1;
		for (int i = 2; i <= n; i++)
			result *= i;
		return result;
	}

	// Question 6: prints "g" on the call and "d" on the return
	static int f(int n) {
		System.out.print("g" + n + " ");
		if (n <= 1) return 1;
		int r = n * f(n - 1);
		System.out.print("d" + n + " ");
		return r;
	}

	// Question 3: the negative check prints a message but does not leave the method; the loop never runs and 1 is returned
	static long factorialQuestion3(int num) {
		if (num < 0) {
			System.out.println("Number cannot be negative.");
		}
		long result = 1;
		for (int i = 1; i <= num; i++) {
			result *= i;
		}
		return result;
	}

	public static void main(String[] args) {
		System.out.println(factorial(4));         // 24
		System.out.println(factorialLoop(4));     // 24
		System.out.println(factorial(5));         // 120 (Question 5)

		System.out.println(f(3));                 // g3 g2 g1 d2 d3 6

		// long overflow: no error is thrown, the value silently wraps around
		System.out.println(factorial(20));        // 2432902008176640000
		System.out.println(factorial(21));        // -4249290049419214848

		try {
			factorial(-1);
		} catch (IllegalArgumentException e) {
			System.out.println("factorial(-1): IllegalArgumentException");
		}

		System.out.println(factorialQuestion3(5));   // 120
		System.out.println(factorialQuestion3(-3));  // Number cannot be negative. / 1
	}
}

/* Expected output:
24
24
120
g3 g2 g1 d2 d3 6
2432902008176640000
-4249290049419214848
factorial(-1): IllegalArgumentException
120
Number cannot be negative.
1
*/
