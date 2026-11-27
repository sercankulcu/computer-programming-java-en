// A String consists of UTF-16 code units (char): a Turkish letter is one char, an emoji is two chars
// (Slide: Unicode and Text).
// The characters are written with Unicode escapes so the source stays ASCII. Expected output: "3", "2 1".
public class UnicodeLength {

	public static void main(String[] args) {
		String tea = "\u00E7ay";                    // "cay" (with c cedilla)
		System.out.println(tea.length());           // 3

		String emoji = "\uD83D\uDE00";              // smiling face: two chars (UTF-16 pair D83D DE00)
		System.out.println(emoji.length() + " " + emoji.codePointCount(0, emoji.length()));   // 2 1
		System.out.printf("%04X %04X%n", (int) emoji.charAt(0), (int) emoji.charAt(1));       // D83D DE00
	}
}

/* Expected output:
3
2 1
D83D DE00
*/
