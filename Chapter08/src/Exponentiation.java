/*
 * Exponentiation: the product accumulator starts at 1 and is multiplied by the base exp times (Slides 31-32).
 * Expected output: 16 (2^4); 16.0 with Math.pow
 */
public class Exponentiation {

    public static void main(String[] args) {
        int base = 2, exp = 4;
        int result = 1;
        for (int i = 0; i < exp; i++) {
            result *= base;
        }
        System.out.println(result);                   // 16
        System.out.println(Math.pow(base, exp));      // 16.0 (returns double)
    }
}

/* Expected output:
16
16.0
*/
