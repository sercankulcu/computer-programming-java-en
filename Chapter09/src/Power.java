/*
 * power: for a negative exponent it calls itself with the positive exponent (Practice Questions 5-6).
 * 2^-2 = 1 / 2^2 = 0.25; 3^0 = 1.0 (the loop never runs).
 * Expected output: 0.25, 1.0, 0.1, 6.25
 */
public class Power {

    static double power(double base, int exp) {
        double result = 1;
        if (exp < 0) {
            result = 1.0 / (power(base, -exp));
        } else {
            for (int i = 0; i < exp; i++) {
                result *= base;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(power(2, -2));    // 0.25
        System.out.println(power(3, 0));     // 1.0
        System.out.println(power(10, -1));   // 0.1
        System.out.println(power(2.5, 2));   // 6.25
    }
}

/* Expected output:
0.25
1.0
0.1
6.25
*/
