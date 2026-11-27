/*
 * Swapping two variables (Variables: "Swapping Two Variables"; Practice Questions 36).
 * The wrong attempt gives 8 8; with a temporary variable 8 5; without one (using a sum) also 8 5.
 */
public class Swap {
    public static void main(String[] args) {
        int a = 5, b = 8;
        a = b;                // wrong attempt
        b = a;
        System.out.println(a + " " + b);   // 8 8

        a = 5; b = 8;         // start over
        int temp = a;         // the right way
        a = b;
        b = temp;
        System.out.println(a + " " + b);   // 8 5

        // Question 36: swap without a temporary variable (if a + b exceeds the int range, the intermediate sum overflows)
        a = 5; b = 8;
        a = a + b;
        b = a - b;
        a = a - b;
        System.out.println(a + " " + b);   // 8 5
    }
}

/* Expected output:
8 8
8 5
8 5
*/
