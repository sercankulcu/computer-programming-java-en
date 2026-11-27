/*
 * Tracing expressions, statements and blocks (Getting Started with Java Study Question 21).
 * c = 40 - 7 * 5 = 5 > 0 -> "Positive", then 5. If b were 9, c would be -5 and the block would be skipped.
 */
public class Calc {
    public static void main(String[] args) {
        int a = 40;
        int b = 7;
        int c = a - b * 5;
        if (c > 0) {
            System.out.println("Positive");
        }
        System.out.println(c);
    }
}

/* Expected output:
Positive
5
*/
