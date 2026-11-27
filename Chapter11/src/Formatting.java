// Formatting with printf and String.format; locale and type mismatch
// (Slide: Formatting with printf; Practice Questions 31, 32).
// Expected output: "Java       3   17.50"; with the Turkish locale "17,50"; "Ada   |  42|  3.14|", "00042|1,234,567";
// Question 32: IllegalFormatConversionException is caught.
import java.util.IllegalFormatConversionException;
import java.util.Locale;

public class Formatting {

	public static void main(String[] args) {
		String name = "Java"; int count = 3; double price = 17.5;
		// %-8s: width 8 left-aligned, %3d: width 3, %7.2f: width 7 with 2 decimals
		System.out.printf(Locale.US, "%-8s %3d %7.2f%n", name, count, price);
		// Without a locale the decimal separator depends on the machine; in Turkish it is a comma
		System.out.printf(Locale.forLanguageTag("tr"), "%-8s %3d %7.2f%n", name, count, price);

		// Question 31
		String name2 = "Ada";
		int count2 = 42;
		double price2 = 3.14159;
		System.out.println(String.format(Locale.US,
				"%-6s|%4d|%6.2f|", name2, count2, price2));   // Ada   |  42|  3.14|
		System.out.println(String.format(Locale.US,
				"%05d|%,d", 42, 1234567));                     // 00042|1,234,567

		// Question 32: %d expects an integer; the compiler does not check, the error comes at run time
		try {
			System.out.printf("%d%n", 3.5);
		} catch (IllegalFormatConversionException e) {
			System.out.println("IllegalFormatConversionException: " + e.getMessage());
		}
		System.out.printf(Locale.US, "%.1f%n", 3.5);        // 3.5
	}
}

/* Expected output:
Java       3   17.50
Java       3   17,50
Ada   |  42|  3.14|
00042|1,234,567
IllegalFormatConversionException: d != java.lang.Double
3.5
*/
