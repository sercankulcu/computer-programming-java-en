/*
 * Limit constants and Math.addExact (Variables: "Limit Constants and Math.addExact").
 * The MIN/MAX values are printed; x + 1 silently overflows, while Math.addExact(x, 1) throws
 * ArithmeticException: integer overflow (caught here).
 */
public class LimitConstants {
    public static void main(String[] args) {
        System.out.println("Integer.MIN_VALUE = " + Integer.MIN_VALUE);
        System.out.println("Integer.MAX_VALUE = " + Integer.MAX_VALUE);
        System.out.println("Long.MIN_VALUE = " + Long.MIN_VALUE);
        System.out.println("Long.MAX_VALUE = " + Long.MAX_VALUE);

        int x = Integer.MAX_VALUE;
        System.out.println(x + 1);   // -2147483648 (silent overflow)
        try {
            System.out.println(Math.addExact(x, 1));
        } catch (ArithmeticException e) {
            System.out.println("ArithmeticException: " + e.getMessage());   // integer overflow
        }
        try {
            System.out.println(Math.addExact(Long.MAX_VALUE, 1L));
        } catch (ArithmeticException e) {
            System.out.println("ArithmeticException: " + e.getMessage());   // long overflow
        }
    }
}

/* Expected output:
Integer.MIN_VALUE = -2147483648
Integer.MAX_VALUE = 2147483647
Long.MIN_VALUE = -9223372036854775808
Long.MAX_VALUE = 9223372036854775807
-2147483648
ArithmeticException: integer overflow
ArithmeticException: long overflow
*/
