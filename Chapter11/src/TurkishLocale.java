// Turkish characters and Locale: the result of toLowerCase / toUpperCase depends on the locale
// (Slide: Turkish Characters and Locale; Practice Question 21).
// The Turkish letters are written with Unicode escapes in the source so it compiles under any encoding
// (dotless lower-case i = \u0131, dotted capital I = \u0130); the output prints the real letters.
// Expected: title, t\u0131tle, \u0130, I, ...
import java.util.Locale;

public class TurkishLocale {

	public static void main(String[] args) {
		Locale tr = Locale.forLanguageTag("tr");
		System.out.println("TITLE".toLowerCase(Locale.ENGLISH));   // title
		System.out.println("TITLE".toLowerCase(tr));               // t\u0131tle  (tItle, dotless i)
		System.out.println("i".toUpperCase(tr));                   // \u0130      (dotted capital I)
		System.out.println("i".toUpperCase(Locale.ENGLISH));       // I
		System.out.println("I".toLowerCase(tr));                   // \u0131
		System.out.println("ISPARTA".toLowerCase(tr));             // \u0131sparta (Question 21: C)
		System.out.println("\u0131sparta".toUpperCase(tr));        // ISPARTA
		System.out.println("TITLE".toLowerCase(tr).equals("title"));       // false
		System.out.println("title".equalsIgnoreCase("TITLE"));             // true
	}
}

/* Expected output:
title
tıtle
İ
I
ı
ısparta
ISPARTA
false
true
*/
