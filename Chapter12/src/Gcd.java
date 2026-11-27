// GCD with Euclid's algorithm: gcd(a, b) = gcd(b, a % b), gcd(a, 0) = |a|
// (Slide: GCD with Euclid: gcd(48, 18); Practice Question 27).
// Expected output: the steps of gcd(48, 18) and 6; gcd(84, 36) = 12
public class Gcd {

	static int gcd(int a, int b) {
		if (b == 0) return Math.abs(a);
		return gcd(b, a % b);
	}

	// The same computation, printing every call
	static int gcdTrace(int a, int b) {
		System.out.println("gcd(" + a + ", " + b + ")");
		if (b == 0) return Math.abs(a);
		return gcdTrace(b, a % b);
	}

	public static void main(String[] args) {
		System.out.println(gcd(48, 18));       // 6
		gcdTrace(48, 18);                      // (48,18) -> (18,12) -> (12,6) -> (6,0)
		System.out.println(gcd(84, 36));       // 12 (Question 27)
	}
}

/* Expected output:
6
gcd(48, 18)
gcd(18, 12)
gcd(12, 6)
gcd(6, 0)
12
*/
