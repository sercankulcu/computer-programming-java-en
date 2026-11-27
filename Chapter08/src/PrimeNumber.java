/*
 * Prime test: divisors are searched from 2 up to the square root (i <= n / i does not overflow)
 * (Slides 33-36). Primes from 1 to n with a nested loop and break.
 * Expected output: 29 -> true, 21 -> false, "2 3 5 7 11 13 17 19"
 */
public class PrimeNumber {

    public static void main(String[] args) {
        int[] tests = {29, 21};
        for (int n : tests) {
            boolean prime = n >= 2;
            for (int i = 2; prime && i <= n / i; i++) {
                if (n % i == 0) prime = false;
            }
            System.out.println(n + " -> " + prime);
        }

        // Slide 36: primes from 1 to n
        int n = 20;
        for (int k = 2; k <= n; k++) {
            boolean prime = true;
            for (int i = 2; i <= k / i; i++) {
                if (k % i == 0) { prime = false; break; }
            }
            if (prime) System.out.print(k + " ");
        }
        System.out.println();
    }
}

/* Expected output:
29 -> true
21 -> false
2 3 5 7 11 13 17 19
*/
