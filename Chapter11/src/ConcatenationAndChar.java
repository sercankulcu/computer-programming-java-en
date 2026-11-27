// The + operator works left to right: concatenation if a String is involved, addition otherwise; char arithmetic
// (Practice Questions 2, 3, 4, 5).
// Expected output: 1234, 46, 1234, 712; 2314; 3345; 98, b, a1, 195.
public class ConcatenationAndChar {

	public static void main(String[] args) {
		// Question 2
		String num1 = "12";
		String num2 = "34";
		String total = num1 + num2;
		System.out.println(total);               // 1234 (concatenation)
		int a = 12, b = 34;
		System.out.println(a + b);               // 46 (addition)
		System.out.println(num1 + 3 + 4);        // 1234 ("12" + 3 -> "123", + 4 -> "1234")
		System.out.println(3 + 4 + num1);        // 712 (3 + 4 = 7 first)

		// Question 3
		String s1 = "23";
		String s2 = "14";
		System.out.println(s1 + s2);             // 2314

		// Question 4: left to right
		System.out.println(1 + 2 + "3" + 4 + 5); // 3345

		// Question 5: char arithmetic
		char k = 'a';
		System.out.println(k + 1);               // 98 (int)
		System.out.println((char) (k + 1));      // b
		System.out.println("" + k + 1);          // a1
		System.out.println('a' + 'b');           // 97 + 98 = 195
	}
}

/* Expected output:
1234
46
1234
712
2314
3345
98
b
a1
195
*/
