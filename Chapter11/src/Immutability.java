// String is immutable: toUpperCase, concat, + return a new object; the result must be assigned
// (Slides: Immutability, Immutability: toUpperCase(); Practice Question 6).
// Expected output: "java", "JAVA", "Merhaba!" (the old object stays the same), Question 6: "java", "JAVA?".
import java.util.Locale;

public class Immutability {

	public static void main(String[] args) {
		String lang = "java";
		lang.toUpperCase();                // the returned new String was not used
		System.out.println(lang);          // java
		lang = lang.toUpperCase();         // the result was assigned to the variable
		System.out.println(lang);          // JAVA

		// s = s + "!" creates a new object; the old "Merhaba" object does not change
		String s = "Merhaba";
		String old = s;
		s = s + "!";
		System.out.println(s + " " + old + " " + (s == old));   // Merhaba! Merhaba false

		// Question 6
		String t = "java";
		t.toUpperCase();
		t.concat("!");
		System.out.println(t);             // java
		t = t.toUpperCase(Locale.ENGLISH) + "?";
		System.out.println(t);             // JAVA?
	}
}

/* Expected output:
java
JAVA
Merhaba! Merhaba false
java
JAVA?
*/
