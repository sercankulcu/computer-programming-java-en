// substring(a, b): a included, b excluded; valid range 0 <= a <= b <= length()
// (Slide: Substring Bounds; Practice Questions 10, 11).
// Expected output: "PRO", "GRAM", "GRAM", "[]"; Question 10: "PRO", "GRAM", "OGR||", "3"; faulty calls are caught.
public class Substrings {

	public static void main(String[] args) {
		String s = "PROGRAM";
		System.out.println(s.substring(0, 3));           // PRO (length 3 - 0 = 3)
		System.out.println(s.substring(3, 7));           // GRAM (the end may be length())
		System.out.println(s.substring(3));              // GRAM (to the end)
		System.out.println("[" + s.substring(2, 2) + "]");   // [] empty string, not an error

		// Question 10
		System.out.println(s.substring(0, 3));
		System.out.println(s.substring(3));
		System.out.println(s.substring(2, 5) + "|" + s.substring(4, 4) + "|");   // OGR||
		System.out.println(s.substring(1, 4).length());                          // 3

		// End > length() or start > end -> runtime error (Question 11: substring(5, 3))
		try {
			System.out.println(s.substring(5, 9));
		} catch (StringIndexOutOfBoundsException e) {
			System.out.println("substring(5, 9): StringIndexOutOfBoundsException");
		}
		try {
			System.out.println(s.substring(5, 3));
		} catch (StringIndexOutOfBoundsException e) {
			System.out.println("substring(5, 3): StringIndexOutOfBoundsException");
		}
		System.out.println("[" + s.substring(7) + "] [" + s.substring(0, 7) + "]");   // [] [PROGRAM]
	}
}

/* Expected output:
PRO
GRAM
GRAM
[]
PRO
GRAM
OGR||
3
substring(5, 9): StringIndexOutOfBoundsException
substring(5, 3): StringIndexOutOfBoundsException
[] [PROGRAM]
*/
