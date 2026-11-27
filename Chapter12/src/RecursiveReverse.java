// Reversing a string with recursion: reverse(s) = reverse(s.substring(1)) + s.charAt(0)
// (Slide: Recursive String Reversal).
// Expected output: cba, kaynak
public class RecursiveReverse {

	static String reverse(String s) {
		if (s.length() <= 1) return s;          // base case
		return reverse(s.substring(1)) + s.charAt(0);
	}

	public static void main(String[] args) {
		System.out.println(reverse("abc"));        // cba
		System.out.println(reverse("kanyak"));     // kaynak
	}
}

/* Expected output:
cba
kaynak
*/
