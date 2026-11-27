/*
 * void methods return no value; the result cannot be assigned to a variable (Slide 10, Practice Question 8).
 * The faulty line is shown as a comment: "incompatible types: void cannot be converted to int".
 * Expected output: "-----" and "---"
 */
public class VoidMethods {

    static void drawLine(int n) {
        for (int i = 0; i < n; i++)
            System.out.print("-");
        System.out.println();
    }

    public static void main(String[] args) {
        drawLine(5);              // -----
        // int x = drawLine(5);   // ERROR: void gives no value
        drawLine(3);              // ---
    }
}

/* Expected output:
-----
---
*/
