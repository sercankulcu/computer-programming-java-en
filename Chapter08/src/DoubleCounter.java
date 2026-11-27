/*
 * The float/double counter trap: 0.1 cannot be represented exactly in binary (Slide 18, Practice Question 17).
 * While x is 0.9999999999999999, x < 1.0 is still true, so the loop runs 11 rounds instead of 10.
 * Expected output: the last x values and n = 11; with an integer counter 10
 */
public class DoubleCounter {

    public static void main(String[] args) {
        int n = 0;
        for (double x = 0; x < 1.0; x += 0.1) {
            n++;
            if (n >= 9) System.out.println("round " + n + ": x = " + x);
        }
        System.out.println(n);    // 11

        // Fix: keep the counter an integer and compute the double value from it
        int count = 0;
        for (int k = 0; k < 10; k++) {
            double x = k * 0.1;
            count++;
        }
        System.out.println(count); // 10
    }
}

/* Expected output:
round 9: x = 0.7999999999999999
round 10: x = 0.8999999999999999
round 11: x = 0.9999999999999999
11
10
*/
