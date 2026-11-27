// Palindrome check: comparing from both ends toward the middle (case and spaces are ignored)
// (Slide: Palindrome: Ignoring Case and Spaces; Practice Question 29).
// Expected output: true, true
import java.util.Locale;

public class Palindrome {

	public static void main(String[] args) {
		String sentence = "Ey Edip Adanada pide ye";
		Locale tr = Locale.forLanguageTag("tr");   // Turkish sentence: lower-case with the Turkish locale
		String t = sentence.toLowerCase(tr).replace(" ", "");
		int left = 0, right = t.length() - 1;
		boolean palindrome = true;
		while (left < right && palindrome) {
			if (t.charAt(left) != t.charAt(right))
				palindrome = false;
			left++; right--;
		}
		System.out.println(palindrome);   // true

		// Question 29: early exit with break
		String s = "Kabak".toLowerCase(tr);
		int left2 = 0, right2 = s.length() - 1;
		boolean palindrome2 = true;
		while (left2 < right2) {
			if (s.charAt(left2) != s.charAt(right2)) {
				palindrome2 = false;
				break;
			}
			left2++; right2--;
		}
		System.out.println(palindrome2);  // true
	}
}

/* Expected output:
true
true
*/
