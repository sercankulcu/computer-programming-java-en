/*
 * Comparing strings: == compares references, equals compares content
 * (Slide 22, Practice Question 24). equals is case-sensitive.
 * Expected output: true false true, then true false true false
 */
public class StringComparison {

    public static void main(String[] args) {
        String s1 = "java";
        String s2 = "java";
        String s3 = new String("java");
        System.out.println(s1 == s2);         // true  (the same string literal)
        System.out.println(s1 == s3);         // false (new creates a new object)
        System.out.println(s1.equals(s3));    // true  (same content)

        // Question 24
        String a = "course";
        String b = "course";
        String c = new String("course");
        System.out.println(a == b);           // true
        System.out.println(a == c);           // false
        System.out.println(a.equals(c));      // true
        System.out.println(c.equals("Course")); // false
    }
}

/* Expected output:
true
false
true
true
false
true
false
*/
