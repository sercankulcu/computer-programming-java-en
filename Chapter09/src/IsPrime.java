/*
 * isPrime method: returns false early when a divisor is found (Slides 34-35).
 * The condition i <= n / i searches up to the square root and avoids overflow like i * i.
 * Expected output: false (15), true (7); primes 1..30 "2 3 5 7 11 13 17 19 23 29"
 */
public class IsPrime {

    static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= n / i; i++)
            if (n % i == 0) return false;
        return true;
    }

    public static void main(String[] args) {
        System.out.println(isPrime(15));   // false
        System.out.println(isPrime(7));    // true

        for (int k = 1; k <= 30; k++)
            if (isPrime(k)) System.out.print(k + " ");
        System.out.println();
    }
}

/* Expected output:
false
true
2 3 5 7 11 13 17 19 23 29
*/
