/*
 * A mixed expression: order and types determine the result (Variables: "A Mixed Expression: a / b * 2.0 + a % b";
 * Practice Questions 28). a = 7, b = 2 -> 7.0 (8.0 with a / 2.0); a = 9, b = 4 -> 4.0 (4.375 with a / 4.0).
 */
public class MixedExpression {
    public static void main(String[] args) {
        int a = 7, b = 2;
        double r = a / b * 2.0 + a % b;
        System.out.println(r);                       // 7.0
        System.out.println(a / 2.0 * 2.0 + a % b);   // 8.0

        // Question 28
        int a2 = 9, b2 = 4;
        double r2 = a2 / b2 * 1.5 + a2 % b2;
        System.out.println(r2);                      // 4.0
        System.out.println(a2 / 4.0 * 1.5 + a2 % b2); // 4.375
    }
}

/* Expected output:
7.0
8.0
4.0
4.375
*/
