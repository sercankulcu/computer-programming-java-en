// Creating a String, indexing (charAt, length()) and charAt out of bounds
// (Slides: String Creation, Indexing; Practice Questions 1, 7, 8, 9).
// Expected output: "Tarkan 0 true null"; "7 G n"; "7 Gn", "3 4 -1", "215"; "3 2"; StringIndexOutOfBoundsException is caught.
public class StringCreation {

	public static void main(String[] args) {
		String name = "Tarkan";          // string literal
		String empty = "";               // a valid String of length 0
		String copy = new String(name);  // always a new object
		String none = null;              // points to no object
		System.out.println(copy + " " + empty.length() + " " + copy.equals(name) + " " + none);

		// Question 1: char c = "A"; is a compile error (a String cannot be assigned to a char)
		// char c = "A";
		char c = 'A';
		String s1 = "A";
		System.out.println(c + " " + s1);

		// Indexing: the first character is 0, the last is length() - 1
		String s = "Giresun";
		System.out.println(s.length() + " " + s.charAt(0) + " " + s.charAt(6));   // 7 G n

		// Question 8: charAt and indexOf
		System.out.println(s.length() + " " + s.charAt(0) + s.charAt(s.length() - 1));  // 7 Gn
		System.out.println(s.indexOf('e') + " " + s.indexOf("su") + " " + s.indexOf('x')); // 3 4 -1
		System.out.println(s.charAt(2) + s.charAt(3));   // 'r' + 'e' = 114 + 101 = 215 (the sum of chars is an int)

		// Question 7: length() is a method for String, length is a field for an array
		String t = "abc";
		int[] a = {1, 2};
		System.out.println(t.length() + " " + a.length);   // 3 2

		// Question 9: valid indices are 0-6; charAt(7) is a runtime error
		try {
			System.out.println(s.charAt(7));
		} catch (StringIndexOutOfBoundsException e) {
			System.out.println("StringIndexOutOfBoundsException: " + e.getMessage());
		}
	}
}

/* Expected output:
Tarkan 0 true null
A A
7 G n
7 Gn
3 4 -1
215
3 2
StringIndexOutOfBoundsException: Index 7 out of bounds for length 7
*/
