// Palindrome check with recursion: compare the ends, call itself for the inner part
// (Slide: Palindrome Check: isPal("kayak", 0, 4)).
// Expected output: true, false
public class RecursivePalindrome {

	static boolean isPal(String s,
						 int left, int right) {
		if (left >= right) return true;         // base case: 0 or 1 characters left
		if (s.charAt(left) != s.charAt(right))
			return false;                       // base case: mismatch
		return isPal(s, left + 1, right - 1);
	}

	public static void main(String[] args) {
		System.out.println(isPal("kayak", 0, 4));   // true
		String k = "kabuk";
		System.out.println(isPal(k, 0, k.length() - 1));   // false
	}
}

/* Expected output:
true
false
*/
