/*
 * Comparing floating-point numbers (Variables: "Floating-Point Numbers"; Practice Questions 30).
 * 0.1 + 0.2 cannot be represented exactly in binary: 0.30000000000000004, == 0.3 -> false;
 * comparing with a small tolerance (epsilon) -> true.
 */
public class FloatingPointComparison {
    public static void main(String[] args) {
        double a = 0.1 + 0.2;
        System.out.println(a);
        System.out.println(a == 0.3);
        System.out.println(Math.abs(a - 0.3) < 1e-9);
        System.out.println("difference = " + (a - 0.3));   // about 5.55E-17
    }
}

/* Expected output:
0.30000000000000004
false
true
difference = 5.551115123125783E-17
*/
