/*
 * The conditional operator ?: produces a value (Slide 21, Practice Questions 22-23).
 * Nested ?: is valid but hard to read.
 * Expected output: 12, "7 odd", "-", "equal"
 */
public class ConditionalOperator {

    public static void main(String[] args) {
        int a = 7, b = 12;
        int max = (a > b) ? a : b;
        System.out.println(max);                  // 12

        // Question 22
        int m = a < b ? a : b;
        String s = m % 2 == 0 ? "even" : "odd";
        System.out.println(m + " " + s);          // 7 odd
        int n = -5;
        String sign = n > 0 ? "+" : n < 0 ? "-" : "0";
        System.out.println(sign);                 // -

        // Question 23
        int c = 5, d = 5;
        System.out.println(c > d ? "a" : c < d ? "b" : "equal");   // equal
    }
}

/* Expected output:
12
7 odd
-
equal
*/
