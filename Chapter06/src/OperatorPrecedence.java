/*
 * Operator precedence and the expression tree (Variables: "Operator Precedence", "The Expression Tree";
 * Practice Questions 25, 27). 2 + 3 * 4 > 10 && 7 % 2 == 1 -> true;
 * Expected: true, true, 7, 9, true.
 */
public class OperatorPrecedence {
    public static void main(String[] args) {
        // Expression tree: 3 * 4 = 12, 2 + 12 = 14, 14 > 10, 7 % 2 = 1, 1 == 1, true && true
        System.out.println(2 + 3 * 4 > 10 && 7 % 2 == 1);

        // Question 25: arithmetic before comparison
        if (1 + 1 + 1 + 1 + 1 == 5) {
            System.out.print("true");
        } else {
            System.out.print("false");
        }
        System.out.println();

        // Question 27
        System.out.println(10 - 4 / 2 * 3 + 7 % 4);   // 10 - 6 + 3 = 7
        System.out.println((10 - 4) / 2 * 3);         // 9
        System.out.println(2 + 3 * 4 > 10 && 7 % 2 == 1);
    }
}

/* Expected output:
true
true
7
9
true
*/
