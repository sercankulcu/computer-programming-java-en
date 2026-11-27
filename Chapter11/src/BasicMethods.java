// Commonly used String methods: length, indexOf, substring, contains, trim, replace
// (Slides: Basic Methods, Commonly Used String Methods; Practice Question 14).
// Expected output: "Programlama 5", "16 true"; Question 14: "[Ali Veli] 8", "ALi VeLi", "true", "bANANa".
import java.util.Locale;

public class BasicMethods {

	public static void main(String[] args) {
		String s = "Java Programlama";
		int length = s.length();
		int pos = s.indexOf("Programlama");
		String sub = s.substring(5, 16);
		boolean has = s.contains("Java");
		System.out.println(sub + " " + pos);        // Programlama 5
		System.out.println(length + " " + has);     // 16 true
		System.out.println(s.toLowerCase(Locale.ENGLISH) + "|" + "  space  ".trim() + "|" + "  space  ".strip() + "|");

		// Question 14: trim, replace, contains
		String k = "  Ali Veli  ";
		String t = k.trim();
		System.out.println("[" + t + "] " + t.length());          // [Ali Veli] 8
		System.out.println(t.replace('l', 'L'));                    // ALi VeLi
		System.out.println(t.toLowerCase(Locale.ENGLISH).contains("veli"));  // true
		System.out.println("banana".replace("an", "AN"));           // bANANa
	}
}

/* Expected output:
Programlama 5
16 true
java programlama|space|space|
[Ali Veli] 8
ALi VeLi
true
bANANa
*/
