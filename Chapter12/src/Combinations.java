// Combination C(n, k) = C(n-1, k-1) + C(n-1, k); base cases k == 0 and k == n; speeding up with memoization
// (Slide: Exercises - combination).
// Expected output: C(5, 2) = 10; C(30, 15) = 155117520 (the call counts without and with memoization are compared).
public class Combinations {

	static long calls = 0;

	static long choose(int n, int k) {
		calls++;
		if (k == 0 || k == n) return 1;     // base cases
		return choose(n - 1, k - 1) + choose(n - 1, k);
	}

	static long chooseMemo(int n, int k, long[][] memo) {
		calls++;
		if (k == 0 || k == n) return 1;
		if (memo[n][k] != 0) return memo[n][k];
		memo[n][k] = chooseMemo(n - 1, k - 1, memo) + chooseMemo(n - 1, k, memo);
		return memo[n][k];
	}

	public static void main(String[] args) {
		System.out.println("C(5, 2) = " + choose(5, 2));   // 10

		calls = 0;
		long a = choose(30, 15);
		System.out.println("plain    C(30, 15) = " + a + ", calls = " + calls);
		calls = 0;
		long b = chooseMemo(30, 15, new long[31][31]);
		System.out.println("memoized C(30, 15) = " + b + ", calls = " + calls);
	}
}

/* Expected output:
C(5, 2) = 10
plain    C(30, 15) = 155117520, calls = 310235039
memoized C(30, 15) = 155117520, calls = 451
*/
