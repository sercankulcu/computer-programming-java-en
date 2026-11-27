/*
 * Absolute value: if the number is negative, its sign is changed (Slides 31-32).
 * Practice Question 37: the positive counterpart of Integer.MIN_VALUE does not fit in an int, so -num is still
 * itself. Expected output: 8, then -2147483648 and true
 */
public class AbsoluteValue {

    public static void main(String[] args) {
        int num = -8;
        if (num < 0) {
            num = -num;
        }
        System.out.println(num);         // 8

        // Question 37: MIN_VALUE overflow
        num = Integer.MIN_VALUE;
        if (num < 0) {
            num = -num;                  // overflow: -(-2147483648) = -2147483648
        }
        System.out.println(num);         // -2147483648
        System.out.println(num < 0);     // true
    }
}

/* Expected output:
8
-2147483648
true
*/
