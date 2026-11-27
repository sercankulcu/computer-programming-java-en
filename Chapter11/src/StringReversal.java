// Reversing a string: with charAt from the end and with StringBuilder.reverse()
// (Slide: Reversing a String; Practice Question 25).
// Expected output: "avaJ", "avaJ", "udrO".
public class StringReversal {

	public static void main(String[] args) {
		String s = "Java";
		String reversed = "";
		for (int i = s.length() - 1; i >= 0; i--)
			reversed += s.charAt(i);
		System.out.println(reversed);              // avaJ
		String t2 = new StringBuilder(s).reverse()
				.toString();
		System.out.println(t2);                    // avaJ

		// Question 25
		String k = "Ordu";
		String reversed2 = "";
		for (int i = k.length() - 1; i >= 0; i--)
			reversed2 += k.charAt(i);
		System.out.println(reversed2);             // udrO
	}
}

/* Expected output:
avaJ
avaJ
udrO
*/
