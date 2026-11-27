/*
 * Short-circuit evaluation (Variables: "Short-Circuit Evaluation"; Practice Questions 29).
 * When b = 0 the left condition is false and a / b is never evaluated (no division by zero).
 * Expected: b = 2 -> "Large ratio"; b = 4 -> "Small ratio" (10 / 4 = 2, 2 > 2 is false).
 */
public class ShortCircuit {
    public static void main(String[] args) {
        int a = 10, b = 0;
        if (b != 0 && a / b > 2) {
            System.out.println("Large ratio");
        }
        b = 2;
        if (b != 0 && a / b > 2) {
            System.out.println("Large ratio");
        }

        // Question 29
        b = 0;
        if (b != 0 && a / b > 2)
            System.out.println("Large ratio");
        b = 4;
        if (b != 0 && a / b > 2)
            System.out.println("Large ratio");
        else
            System.out.println("Small ratio");

        // With the conditions reversed the program would crash when b = 0
        b = 0;
        try {
            if (a / b > 2 && b != 0)
                System.out.println("Large ratio");
        } catch (ArithmeticException e) {
            System.out.println("Reversed order: ArithmeticException: " + e.getMessage());
        }
    }
}

/* Expected output:
Large ratio
Small ratio
Reversed order: ArithmeticException: / by zero
*/
