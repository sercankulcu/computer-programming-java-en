/*
 * The Math class (Variables: "The Math Class"; Practice Questions 37). It lives in java.lang, so no import is needed.
 * sqrt and pow return double; round returns long and rounds halves up.
 * Expected last line: "3 -2 4.0 8.0".
 */
public class MathClass {
    public static void main(String[] args) {
        System.out.println(Math.PI);           // 3.141592653589793
        System.out.println(Math.sqrt(16));     // 4.0
        System.out.println(Math.pow(2, 10));   // 1024.0
        System.out.println(Math.abs(-7));      // 7
        System.out.println(Math.max(3, 8));    // 8
        System.out.println(Math.min(3, 8));    // 3
        System.out.println(Math.round(2.5));   // 3
        System.out.println(Math.round(-2.5));  // -2

        // Question 37
        System.out.println(Math.round(2.5) + " "
            + Math.round(-2.5) + " " + Math.sqrt(16)
            + " " + Math.pow(2, 3));
    }
}

/* Expected output:
3.141592653589793
4.0
1024.0
7
8
3
3
-2
3 -2 4.0 8.0
*/
