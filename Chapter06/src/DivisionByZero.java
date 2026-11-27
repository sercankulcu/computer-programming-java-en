/*
 * Division by zero and special values (Variables: "Division by Zero and Special Values"; Practice Questions 26).
 * Integer 1 / 0 throws ArithmeticException (caught here); floating point produces Infinity and NaN.
 * The sign of the remainder is the sign of the dividend: -7 % 3 = -1, 7 % -3 = 1; 5.5 % 2 = 1.5.
 */
public class DivisionByZero {
    public static void main(String[] args) {
        try {
            System.out.println(1 / 0);
        } catch (ArithmeticException e) {
            System.out.println("ArithmeticException: " + e.getMessage());
        }
        System.out.println(1.0 / 0);       // Infinity
        System.out.println(-1.0 / 0);      // -Infinity
        double nan = 0.0 / 0;
        System.out.println(nan);           // NaN
        System.out.println(nan == nan);    // false
        System.out.println(nan != nan);    // true
        System.out.println(Double.isNaN(nan));   // true

        // Question 26
        System.out.println(-7 % 3);
        System.out.println(7 % -3);
        System.out.println(5.5 % 2);
        System.out.println(1.0 / 0);
        System.out.println(0.0 / 0 == 0.0 / 0);
    }
}

/* Expected output:
ArithmeticException: / by zero
Infinity
-Infinity
NaN
false
true
true
-1
1
1.5
Infinity
false
*/
