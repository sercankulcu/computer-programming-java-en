// Tail recursion: the recursive call is the last operation, the result is carried in an accumulator parameter
// (Slide: Tail Recursion, Code Tracing: fact(4, 1); Practice Questions 25, 26).
// Expected output: the chain fact(4, 1) -> fact(3, 4) -> fact(2, 12) -> fact(1, 24) and 24.
public class TailRecursion {

	static long fact(int n, long acc) {
		if (n <= 1) return acc;
		return fact(n - 1, n * acc);   // nothing left to do after the call
	}

	// The same method, printing the chain
	static long factTrace(int n, long acc) {
		System.out.print("fact(" + n + ", " + acc + ")");
		if (n <= 1) {
			System.out.println();
			return acc;
		}
		System.out.print(" -> ");
		return factTrace(n - 1, n * acc);
	}

	public static void main(String[] args) {
		System.out.println(fact(4, 1)); // 24
		System.out.println(factTrace(4, 1));
		// Note: Java does not guarantee tail-call optimization; every call still opens a new stack frame.
	}
}

/* Expected output:
24
fact(4, 1) -> fact(3, 4) -> fact(2, 12) -> fact(1, 24)
24
*/
