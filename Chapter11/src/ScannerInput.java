// Text input with Scanner: next() reads a word, nextLine() reads a line; the leftover line-end trap
// (Slides: Text Input with Scanner, Code Tracing: next() and nextLine(); Practice Question 22).
// A fixed string is read instead of the in: as if the user typed "Ada" + Enter, then "Giresun Merkez" + Enter.
// Expected output: "Ada | Giresun Merkez" and Question 22: "Ada||".
import java.util.Scanner;

public class ScannerInput {

	public static void main(String[] args) {
		// In a real program: Scanner in = new Scanner(System.in);
		Scanner in = new Scanner("Ada\nGiresun Merkez\n");
		String word = in.next();     // "Ada"; the line end stays in the buffer
		in.nextLine();               // consumes the leftover line end (returns "")
		String line = in.nextLine(); // "Giresun Merkez" (spaces included)
		System.out.println(word + " | " + line);

		// Question 22: if the nextLine() in between is forgotten, the line becomes an empty string
		Scanner in2 = new Scanner("Ada\nGiresun Merkez\n");
		String word2 = in2.next();
		String line2 = in2.nextLine();
		System.out.println(word2 + "|" + line2 + "|");   // Ada||
	}
}

/* Expected output:
Ada | Giresun Merkez
Ada||
*/
