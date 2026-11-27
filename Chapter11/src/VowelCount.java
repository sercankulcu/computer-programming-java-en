// Vowel counting: using indexOf to check whether a character is in the vowels string
// (Slide: Vowel Counting; Practice Question 26).
// The Turkish letters are written with Unicode escapes so the source compiles under any encoding:
// \u0131 = dotless i, \u00F6 = o umlaut, \u00FC = u umlaut. Expected output: 5 ("Merhaba D\u00FCnya"), 3 ("Giresun").
import java.util.Locale;

public class VowelCount {

	public static void main(String[] args) {
		Locale tr = Locale.forLanguageTag("tr");
		String s = "Merhaba D\u00FCnya".toLowerCase(tr);
		String vowels = "ae\u0131io\u00F6u\u00FC";     // a e (dotless i) i o (o umlaut) u (u umlaut)
		int count = 0;
		for (int i = 0; i < s.length(); i++) {
			char c = s.charAt(i);
			if (vowels.indexOf(c) >= 0) count++;
		}
		System.out.println(count);   // 5 (e, a, a, u umlaut, a)

		// Question 26
		String g = "Giresun".toLowerCase(tr);
		int count2 = 0;
		for (int i = 0; i < g.length(); i++) {
			if (vowels.indexOf(g.charAt(i)) >= 0)
				count2++;
		}
		System.out.println(count2);  // 3 (i, e, u)
	}
}

/* Expected output:
5
3
*/
