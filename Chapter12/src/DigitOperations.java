// Digit sum, digit count and printing before/after the recursive call
// (Slide: Digit Sum: digitSum(472); Practice Questions 13, 14, 15, 16).
// Expected output: 13, 13 (negative), 17; "6", "1 3"; digitCount(0) = 0 (faulty); "274 472".
public class DigitOperations {

	// The version from the slide: absolute value first for negative numbers (with long, no overflow)
	static int digitSum(int n) {
		long m = Math.abs((long) n);
		return digitSumPos(m);
	}

	static int digitSumPos(long n) {
		if (n < 10) return (int) n;
		return (int) (n % 10)
				+ digitSumPos(n / 10);
	}

	// Question 13: a simple version only for non-negative numbers
	static int digitSumSimple(int n) {
		if (n < 10) return n;
		return n % 10 + digitSumSimple(n / 10);
	}

	// Question 14: recursive digit count
	static int digits(int n) {
		n = Math.abs(n);
		if (n < 10) return 1;
		return 1 + digits(n / 10);
	}

	// Question 15: the while version never runs for 0 and returns 0 (0 actually has one digit)
	static int digitCount(int num) {
		int count = 0;
		num = Math.abs(num);
		while (num > 0) {
			num /= 10;
			count++;
		}
		return count;
	}

	// Question 16: print first, then call -> the digits come out in reverse order
	static void printA(int n) {
		if (n == 0) return;
		System.out.print(n % 10);
		printA(n / 10);
	}

	// Call first, then print -> the digits come out in the correct order
	static void printB(int n) {
		if (n == 0) return;
		printB(n / 10);
		System.out.print(n % 10);
	}

	public static void main(String[] args) {
		System.out.println(digitSum(472));        // 13
		System.out.println(digitSum(-472));       // 13
		System.out.println(digitSumSimple(908));  // 17

		System.out.println(digits(123456));                        // 6
		System.out.println(digits(0) + " " + digits(-470));        // 1 3
		System.out.println(digitCount(0) + " " + digitCount(-470));   // 0 3

		printA(472);
		System.out.print(" ");
		printB(472);
		System.out.println();                     // 274 472
	}
}

/* Expected output:
13
13
17
6
1 3
0 3
274 472
*/
