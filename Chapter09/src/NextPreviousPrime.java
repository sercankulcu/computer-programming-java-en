/*
 * Using methods together: nextPrime and previousPrime call isPrime
 * (Practice Questions 24-26). isPrime is written differently in two questions, so the two are named separately here.
 * Expected output: "14 is not prime", "15 is not prime", "16 is not prime", "17 is prime";
 *                  previousPrime: 97, 19, 2, -1
 */
public class NextPreviousPrime {

    // The version from Question 24: no num <= 1 check (wrongly says "prime" for 0 and 1)
    static boolean isPrime(int num) {
        for (int i = 2; i < num; i++)
            if (num % i == 0) return false;
        return true;
    }

    // The version from Question 25: false for num <= 1
    static boolean isPrime2(int num) {
        if (num <= 1) return false;
        for (int i = 2; i < num; i++)
            if (num % i == 0) return false;
        return true;
    }

    // ++num: incremented first, then checked; 13 itself is not checked
    static void nextPrime(int num) {
        while (true) {
            if (isPrime(++num) == true) {
                System.out.println(num + " is prime");
                break;
            } else {
                System.out.println(num + " is not prime");
            }
        }
    }

    static int previousPrime(int num) {
        int previous = num - 1;
        while (previous > 1) {
            if (isPrime2(previous)) return previous;
            previous--;
        }
        return -1;                 // no smaller prime
    }

    public static void main(String[] args) {
        nextPrime(13);

        System.out.println(previousPrime(100));   // 97
        System.out.println(previousPrime(20));    // 19
        System.out.println(previousPrime(3));     // 2
        System.out.println(previousPrime(2));     // -1
    }
}

/* Expected output:
14 is not prime
15 is not prime
16 is not prime
17 is prime
97
19
2
-1
*/
