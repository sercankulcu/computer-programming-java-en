// Application: splitting an e-mail address with indexOf and substring
// (Slide: Application: Splitting an E-mail; Practice Question 12).
// Expected output: "ali / gru.edu", "A", "KAYA, ece".
import java.util.Locale;

public class EmailParsing {

	public static void main(String[] args) {
		String email = "ali@gru.edu";
		int at = email.indexOf('@');
		String user = email.substring(0, at);
		String domain = email.substring(at + 1);
		char first = email.charAt(0);
		System.out.println(user + " / " + domain);        // ali / gru.edu
		System.out.println(Character.toUpperCase(first)); // A

		// Question 12: first and last name from the e-mail
		String s = "ece.kaya@uni.tr";
		int at2 = s.indexOf('@');
		String name = s.substring(0, at2);
		int dot = name.indexOf('.');
		String firstName = name.substring(0, dot);
		String lastName = name.substring(dot + 1);
		// Note: toUpperCase() without arguments turns 'i' into a dotted capital I in the Turkish locale;
		// in technical text Locale.ENGLISH is given.
		System.out.println(lastName.toUpperCase(Locale.ENGLISH) + ", " + firstName);   // KAYA, ece
	}
}

/* Expected output:
ali / gru.edu
A
KAYA, ece
*/
