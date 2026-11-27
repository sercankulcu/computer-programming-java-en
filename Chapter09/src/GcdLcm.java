/*
 * gcd (Euclid's algorithm) and lcm, which calls it (Slides 36-37, Practice Question 30).
 * In lcm, dividing first and then multiplying (a / gcd * b) keeps the intermediate result from overflowing.
 * Expected output: 6, 36, "12 12"
 */
public class GcdLcm {

    static int gcd(int a, int b) {
        while (b != 0) {
            int r = a % b;
            a = b;
            b = r;
        }
        return Math.abs(a);
    }

    static int lcm(int a, int b) {
        if (a == 0 || b == 0) return 0;
        return Math.abs(a / gcd(a, b) * b);
    }

    public static void main(String[] args) {
        System.out.println(gcd(48, 18));   // 6
        System.out.println(lcm(12, 18));   // 36
        System.out.println(gcd(84, 36) + " " + lcm(4, 6));   // 12 12
    }
}

/* Expected output:
6
36
12 12
*/
