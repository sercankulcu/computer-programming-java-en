// == compares references, equals compares contents; the string pool and equals with null
// (Slides: The Difference Between == and equals, String Pool; Practice Questions 17, 20).
// Expected output: false, true, true; Question 17: false, true, true, true; Question 20: false and a caught NullPointerException.
public class EqualityComparison {

	public static void main(String[] args) {
		String a = "Giresun";
		String b = new String("Giresun");   // a new object outside the pool
		String c = "Giresun";               // the same object in the pool
		System.out.println(a == b);      // false
		System.out.println(a == c);      // true
		System.out.println(a.equals(b)); // true

		// Question 17
		String x = "Ordu";
		String y = new String("Ordu");
		String z = "Ordu";
		System.out.println(x == y);            // false
		System.out.println(x == z);            // true
		System.out.println(x.equals(y));       // true
		System.out.println(x == y.intern());   // true (intern returns the object in the pool)

		// Question 20: writing the constant on the left prevents a NullPointerException
		String empty = null;
		System.out.println("constant".equals(empty));   // false
		try {
			System.out.println(empty.equals("constant"));
		} catch (NullPointerException e) {
			System.out.println("NullPointerException");
		}
	}
}

/* Expected output:
false
true
true
false
true
true
true
false
NullPointerException
*/
