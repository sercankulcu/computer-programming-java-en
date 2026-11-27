/*
 * The prime number algorithm with the square-root bound (Algorithms: "Example: Prime Number",
 * Study Questions 13, 14 and 15). 29 -> prime (4 divisors tried), 21 and 91 -> not prime
 * (91 takes 6 % operations). The i * i < n mistake takes 49 for a prime. nextPrime(24) -> 29, previousPrime(100) -> 97.
 */
public class PrimeNumber {

    static int modCount;   // number of % operations performed

    static boolean isPrime(int n) {
        if (n < 2) return false;
        int i = 2;
        while (i * i <= n) {
            modCount++;
            if (n % i == 0) return false;   // the search stops at the first divisor
            i = i + 1;
        }
        return true;
    }

    // Question 14: what if the condition is mistakenly written as i * i < n
    static boolean buggyIsPrime(int n) {
        if (n < 2) return false;
        int i = 2;
        while (i * i < n) {
            if (n % i == 0) return false;
            i = i + 1;
        }
        return true;
    }

    // Question 15: increment before the test (++number); the number itself is not tested
    static int nextPrime(int number) {
        while (true) {
            number = number + 1;
            if (isPrime(number)) {
                System.out.println(number + " is a prime number");
                return number;
            } else {
                System.out.println(number + " is not a prime number");
            }
        }
    }

    static int previousPrime(int number) {
        do {
            number = number - 1;
        } while (!isPrime(number));
        return number;
    }

    public static void main(String[] args) {
        int[] inputs = {29, 21, 91, 1, 2};
        for (int n : inputs) {
            modCount = 0;
            System.out.println(n + ": " + (isPrime(n) ? "prime" : "not prime") + " (" + modCount + " times %)");
        }

        System.out.println("49 with the i * i < n mistake: " + (buggyIsPrime(49) ? "prime" : "not prime")
                + " (correct: " + (isPrime(49) ? "prime" : "not prime") + ")");

        nextPrime(24);
        System.out.println("previousPrime(100) = " + previousPrime(100));
    }
}

/* Expected output:
29: prime (4 times %)
21: not prime (2 times %)
91: not prime (6 times %)
1: not prime (0 times %)
2: prime (0 times %)
49 with the i * i < n mistake: prime (correct: not prime)
25 is not a prime number
26 is not a prime number
27 is not a prime number
28 is not a prime number
29 is a prime number
previousPrime(100) = 97
*/
