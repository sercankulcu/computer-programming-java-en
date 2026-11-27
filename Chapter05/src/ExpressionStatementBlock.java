/*
 * Expression, statement and block (Getting Started with Java: "Expression, Statement and Block Step by Step").
 * price * qty = 360 > 300, so the block runs. Expected: "Discount";
 * with qty = 2 the total would be 240 and the block would be skipped.
 */
public class ExpressionStatementBlock {
    public static void main(String[] args) {
        int price = 120;           // declaration statement
        int qty = 3;               // declaration statement
        int total = price * qty;   // expression + assignment
        if (total > 300) {         // condition + block
            System.out.println("Discount");
        }

        qty = 2;
        total = price * qty;       // 240
        if (total > 300) {
            System.out.println("Discount");
        }
        System.out.println("total for qty = 2 is " + total + " (block skipped)");
    }
}

/* Expected output:
Discount
total for qty = 2 is 240 (block skipped)
*/
