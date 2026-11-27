// Recursive power, fast power (halving the exponent) and negative exponents
// (Slides: Recursive Power, Fast Power, Overflow and Edge Cases; Practice Questions 8, 9, 10, 11, 12).
// Expected output: 16, 1024; 32.0, 0.125, 1.0, 0.0625; "0.25 27.0"; power(2, -1) StackOverflowError;
// 3^16 = 43046721: fastPow 6 calls, power 17 calls.
public class Exponentiation {

	static int calls = 0;

	// n decreases by 1 in every call: n + 1 calls
	static long power(long base, int n) {
		calls++;
		if (n == 0) return 1;
		return base * power(base, n - 1);
	}

	// the exponent is halved in every call: about log2(exp) + 2 calls
	static long fastPow(long base, int exp) {
		if (exp < 0) throw new IllegalArgumentException("exp < 0");
		calls++;
		if (exp == 0) return 1;
		long half = fastPow(base, exp / 2);
		if (exp % 2 == 0) return half * half;
		return half * half * base;
	}

	// Questions 8, 9: for a negative exponent it calls itself once with the positive exponent
	static double powerCalc(double base, int exp) {
		double result = 1;
		if (exp < 0) {
			result = 1.0 / (powerCalc(base, -exp));
		} else {
			for (int i = 0; i < exp; i++)
				result *= base;
		}
		return result;
	}

	// Question 11: fully recursive, supports negative exponents
	static double powerFull(double b, int n) {
		if (n < 0) return 1.0 / powerFull(b, -n);
		if (n == 0) return 1;
		return b * powerFull(b, n - 1);
	}

	public static void main(String[] args) {
		System.out.println(power(2, 4));          // 16
		System.out.println(fastPow(2, 10));       // 1024

		System.out.println(powerCalc(2, 5));      // 32.0
		System.out.println(powerCalc(2, -3));     // 0.125
		System.out.println(powerCalc(5, 0));      // 1.0
		System.out.println(powerCalc(4, -2));     // 0.0625 (Question 9)

		System.out.println(powerFull(2, -2) + " " + powerFull(3, 3));   // 0.25 27.0

		// Question 10: with a negative exponent the base case (n == 0) is never reached
		try {
			power(2, -1);
		} catch (StackOverflowError e) {
			System.out.println("power(2, -1): StackOverflowError");
		}

		// Question 12: call counts
		calls = 0;
		long h = fastPow(3, 16);
		System.out.println(h + " fastPow calls: " + calls);   // 43046721, 6
		calls = 0;
		long d = power(3, 16);
		System.out.println(d + " power calls: " + calls);     // 43046721, 17
	}
}

/* Expected output:
16
1024
32.0
0.125
1.0
0.0625
0.25 27.0
power(2, -1): StackOverflowError
43046721 fastPow calls: 6
43046721 power calls: 17
*/
