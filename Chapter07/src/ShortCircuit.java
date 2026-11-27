/*
 * Short circuit: && and || do not evaluate the right side once the result is known; & and |
 * evaluate both sides (Slide 20, Practice Questions 18-19).
 * Expected output: the safe condition is false; with & an ArithmeticException is caught;
 *                  count: 1 2 1 2; Question 19: B, C and k = 1
 */
public class ShortCircuit {

    static int count = 0;

    static boolean check(boolean v) {
        count++;
        return v;
    }

    public static void main(String[] args) {
        int a = 10, b = 0;
        if (b != 0 && a / b > 1) {         // safe: a / b is never evaluated
            System.out.println("greater");
        } else {
            System.out.println("Safe with &&: condition is false");
        }
        try {
            if (b != 0 & a / b > 1) {      // ArithmeticException: / by zero
                System.out.println("greater");
            }
        } catch (ArithmeticException e) {
            System.out.println("Error with &: " + e.getMessage());
        }

        // Question 18: count = 0 before each expression
        count = 0;
        boolean s1 = check(false) && check(true);
        System.out.println("(1) " + s1 + " count=" + count);   // 1
        count = 0;
        boolean s2 = check(false) & check(true);
        System.out.println("(2) " + s2 + " count=" + count);   // 2
        count = 0;
        boolean s3 = check(true) || check(false);
        System.out.println("(3) " + s3 + " count=" + count);   // 1
        count = 0;
        boolean s4 = check(true) | check(false);
        System.out.println("(4) " + s4 + " count=" + count);   // 2

        // Question 19: which ++k runs?
        int k = 0;
        if (k > 0 && ++k > 0)
            System.out.println("A");
        if (k == 0 || ++k > 0)
            System.out.println("B");
        if (k == 0 | ++k > 0)
            System.out.println("C");
        System.out.println(k);   // 1
    }
}

/* Expected output:
Safe with &&: condition is false
Error with &: / by zero
(1) false count=1
(2) false count=2
(3) true count=1
(4) true count=2
B
C
1
*/
