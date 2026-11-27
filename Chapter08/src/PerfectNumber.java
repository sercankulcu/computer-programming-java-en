/*
 * Perfect number: the sum of its divisors other than itself equals the number (Slide 29).
 * It is enough to search for divisors up to n / 2.
 * Expected output: 28 -> true, 12 -> false; between 1 and 1000: 6 28 496
 */
public class PerfectNumber {

    public static void main(String[] args) {
        int[] tests = {28, 12};
        for (int n : tests) {
            int sum = 0;
            for (int i = 1; i <= n / 2; i++) {
                if (n % i == 0) sum += i;
            }
            System.out.println(n + " -> " + (sum == n));
        }

        for (int n = 2; n <= 1000; n++) {
            int sum = 0;
            for (int i = 1; i <= n / 2; i++) {
                if (n % i == 0) sum += i;
            }
            if (sum == n) System.out.print(n + " ");
        }
        System.out.println();
    }
}

/* Expected output:
28 -> true
12 -> false
6 28 496
*/
