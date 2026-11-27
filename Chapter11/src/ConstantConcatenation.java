// Compile-time constant concatenation and intern: which expression is the pooled "ab" object?
// (Slide: Constant Concatenation and intern; Practice Question 18).
// Expected output: true, true, false, true, true; Question 18 options: true, false, false, false.
public class ConstantConcatenation {

	public static void main(String[] args) {
		String a = "a", b = "b";
		String r = a + b;                 // a new object at run time
		final String f = "a";             // final: the compiler concatenates it as a constant
		System.out.println(("a" + "b") == "ab");  // true
		System.out.println((f + "b") == "ab");    // true
		System.out.println(r == "ab");            // false
		System.out.println(r.equals("ab"));       // true
		System.out.println(r.intern() == "ab");   // true

		// Question 18 options: only A is true
		System.out.println("A) " + ((f + "b") == "ab"));             // true
		System.out.println("B) " + (r == "ab"));                     // false
		System.out.println("C) " + ((a + "b") == "ab"));             // false
		System.out.println("D) " + (new String("ab") == "ab"));      // false
	}
}

/* Expected output:
true
true
false
true
true
A) true
B) false
C) false
D) false
*/
