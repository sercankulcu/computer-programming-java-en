/*
 * Practice Question 39: 13! does not fit in an int; overflow silently gives a wrong result.
 * 12! = 479001600 is below the int limit; 13! = 6227020800 needs a long.
 * Expected output: 1932053504 with int (wrong), 6227020800 with long
 */
public class FactorialOverflow {

    public static void main(String[] args) {
        int result = 1;
        for (int i = 1; i <= 13; i++) {
            result *= i;
        }
        System.out.println(result);       // 1932053504 (overflow)

        long correct = 1;
        for (int i = 1; i <= 13; i++) {
            correct *= i;
        }
        System.out.println(correct);      // 6227020800

        // To catch the overflow: Math.multiplyExact throws an exception
        try {
            int s = 1;
            for (int i = 1; i <= 13; i++) {
                s = Math.multiplyExact(s, i);
            }
            System.out.println(s);
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

/* Expected output:
1932053504
6227020800
Error: integer overflow
*/
