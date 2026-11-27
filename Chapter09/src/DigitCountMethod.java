/*
 * First the method contract, then the body: digitCount (Slides 29, 32-33).
 * Task: returns the number of decimal digits. Input: any int.
 * Output: 1..10; 1 for 0, 3 for -507. long holds the absolute value of Integer.MIN_VALUE.
 * Expected output: 3, 1, 10
 */
public class DigitCountMethod {

    static int digitCount(int num) {
        long rest = Math.abs((long) num);
        if (rest == 0) return 1;
        int count = 0;
        while (rest > 0) {
            count++;
            rest /= 10;
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(digitCount(-507));               // 3
        System.out.println(digitCount(0));                  // 1
        System.out.println(digitCount(Integer.MIN_VALUE));  // 10
    }
}

/* Expected output:
3
1
10
*/
