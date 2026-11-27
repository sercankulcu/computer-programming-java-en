/*
 * combination calls factorial three times (Practice Question 12): C(n, r) = n! / (r! (n-r)!).
 * Expected output: 6 (C(4,2) = 24 / (2 * 2)), 10 (C(5,3))
 */
public class Combination {

    static long factorial(int n) {
        long result = 1;
        for (int i = 2; i <= n; i++)
            result *= i;
        return result;
    }

    static long combination(int n, int r) {
        return factorial(n)
            / (factorial(r) * factorial(n - r));
    }

    public static void main(String[] args) {
        System.out.println(combination(4, 2));   // 6
        System.out.println(combination(5, 3));   // 10
    }
}

/* Expected output:
6
10
*/
