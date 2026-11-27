// StringBuilder: a mutable buffer; append, toString, reverse
// (Slides: Concatenation and StringBuilder, Code Tracing: Concatenation with StringBuilder; Practice Questions 23, 24).
// Expected output: "1 2 3 |"; Question 23: "ab1-2-3- -3-2-1ba"; the same result with + in a loop and with StringBuilder.
public class StringBuilderExample {

	public static void main(String[] args) {
		StringBuilder text = new StringBuilder();
		for (int i = 1; i <= 3; i++) {
			text.append(i).append(' ');    // appends to the same object, can be chained
		}
		String result = text.toString();
		System.out.println(result + "|");  // 1 2 3 |

		// Question 23: reverse reverses the buffer itself; s is not affected
		StringBuilder sb = new StringBuilder("ab");
		for (int i = 1; i <= 3; i++) {
			sb.append(i).append('-');
		}
		String s = sb.toString();
		sb.reverse();
		System.out.println(s + " " + sb);   // ab1-2-3- -3-2-1ba

		// Question 24: s = s + i in a loop creates a new String every round and copies the old one
		String joined = "";
		for (int i = 0; i < 10; i++)
			joined = joined + i;                // 10 separate String objects
		StringBuilder buffer = new StringBuilder();
		for (int i = 0; i < 10; i++)
			buffer.append(i);                   // a single buffer
		System.out.println(joined + " " + buffer + " " + joined.equals(buffer.toString()));
	}
}

/* Expected output:
1 2 3 |
ab1-2-3- -3-2-1ba
0123456789 0123456789 true
*/
