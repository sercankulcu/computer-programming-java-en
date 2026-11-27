// equalsIgnoreCase, startsWith, endsWith and compareTo (lexicographic order)
// (Slides: Comparison Methods, compareTo: Character and Length Difference; Practice Questions 15, 19).
// Expected output: true true true true; 4, -3; Question 15: false; Question 19: 4, -3, -32, 0.
public class ComparisonMethods {

	public static void main(String[] args) {
		System.out.println("abc".equals("abc"));                 // true
		System.out.println("Java".equalsIgnoreCase("JAVA"));     // true
		System.out.println("Giresun".startsWith("Gir"));         // true
		System.out.println("Giresun".endsWith("sun"));           // true

		// Difference of the first differing characters: 'e' - 'a' = 4
		String x = "elma";
		String y = "armut";
		System.out.println(x.compareTo(y)); // 4
		// If one is a prefix of the other, the length difference: 4 - 7 = -3
		String k = "kedi";
		System.out.println(k.compareTo("kediler")); // -3

		// Question 15: startsWith is case-sensitive
		System.out.println("Giresun".startsWith("gir"));         // false

		// Question 19
		System.out.println("elma".compareTo("armut"));   // 4
		System.out.println("kedi".compareTo("kediler")); // -3
		System.out.println("Ali".compareTo("ali"));      // 'A' - 'a' = 65 - 97 = -32
		System.out.println("abc".compareTo("abc"));      // 0
	}
}

/* Expected output:
true
true
true
true
4
-3
false
4
-3
-32
0
*/
