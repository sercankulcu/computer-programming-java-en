// Word counting: counting space-to-letter transitions and counting with split(" +")
// (Slide: Word Counting (space transitions); Practice Question 30).
// Expected output: 3, 3
public class WordCount {

	public static void main(String[] args) {
		String text = "Ali  ata bak";
		int words = 0;
		boolean inside = false;           // are we inside a word right now?
		for (int i = 0; i < text.length(); i++) {
			char c = text.charAt(i);
			if (c != ' ' && !inside) {    // a new word started
				words++;
				inside = true;
			} else if (c == ' ') inside = false;
		}
		System.out.println(words);        // 3

		// Question 30: trim + split(" +")
		String s = "  Ali ata  bak ";
		System.out.println(s.trim().split(" +").length);   // 3
	}
}

/* Expected output:
3
3
*/
