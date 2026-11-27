/*
 * Digit count: counting by dividing by 10 with do-while; 0 also has 1 digit (Slides 23-24,
 * Practice Question 36). Using long keeps the absolute value of Integer.MIN_VALUE from overflowing.
 * Expected output: 3, then 0 -> 1, 7 -> 1, 12345 -> 5, -507 -> 3
 */
public class DigitCount {

    // Question 36: as a method
    public static int digitCount(int num) {
        num = Math.abs(num);
        int digitCount = 0;
        do {
            digitCount++;
            num /= 10;
        } while (num > 0);
        return digitCount;
    }

    public static void main(String[] args) {
        int num = -507;
        long rest = num;
        if (rest < 0) rest = -rest;
        int digits = 0;
        do {
            digits++;
            rest /= 10;
        } while (rest > 0);
        System.out.println(digits);   // 3

        int[] tests = {0, 7, 12345, -507};
        for (int s : tests) {
            System.out.println(s + " -> " + digitCount(s));
        }
    }
}

/* Expected output:
3
0 -> 1
7 -> 1
12345 -> 5
-507 -> 3
*/
