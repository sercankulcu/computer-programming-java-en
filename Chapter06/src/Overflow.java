/*
 * Integer overflow: the value silently wraps around to the other end (Variables: "Overflow: Integer.MAX_VALUE + 1";
 * Practice Questions 6, 7, 8). Expected: "-2147483648 -128", -127, "127 -32767",
 * and m + 1 / long a / long c / Math.abs(MIN_VALUE): -2147483648, -2147483648, 2147483648, -2147483648.
 */
public class Overflow {
    public static void main(String[] args) {
        int x = Integer.MAX_VALUE;
        x++;
        byte b = 127;
        b++;
        System.out.println(x + " " + b);

        // Question 6: byte 127 is incremented twice
        byte y = 127;
        y++;
        y++;
        System.out.println(y);

        // Question 7: byte and short wrap around
        byte b2 = -128;
        b2--;
        short s = 32767;
        s += 2;
        System.out.println(b2 + " " + s);

        // Question 8: addition at the int limit
        int m = Integer.MAX_VALUE;
        System.out.println(m + 1);
        long a = m + 1;        // the addition is done in int first (overflows), then widened to long
        System.out.println(a);
        long c = m + 1L;       // one operand is long: the addition is done in long
        System.out.println(c);
        System.out.println(Math.abs(Integer.MIN_VALUE));
    }
}

/* Expected output:
-2147483648 -128
-127
127 -32767
-2147483648
-2147483648
2147483648
-2147483648
*/
