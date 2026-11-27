/*
 * Reversing a number and the palindrome check: rev = rev * 10 + digit (Slide 27).
 * Expected output: 1221 and true; for 1234 4321 and false
 */
public class ReversePalindrome {

    public static void main(String[] args) {
        int[] tests = {1221, 1234};
        for (int num : tests) {
            int rest = num, rev = 0;
            while (rest > 0) {
                int digit = rest % 10;
                rev = rev * 10 + digit;
                rest /= 10;
            }
            System.out.println(rev);
            System.out.println(rev == num);  // palindrome?
        }
    }
}

/* Expected output:
1221
true
4321
false
*/
