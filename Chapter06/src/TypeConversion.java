/*
 * Type conversion: widening is automatic, narrowing needs an explicit cast (Variables: "Type Conversion",
 * "Overflow and Truncation in Conversions"; Practice Questions 9, 12). Expected: 7.0 9 9.8 2 2.5;
 * (byte) 200 = -56, (int) 3000000000L = -1294967296, (int) -2.7 = -2, Math.round(-2.7) = -3.
 */
public class TypeConversion {
    public static void main(String[] args) {
        int count = 7;
        double wide = count;       // 7.0
        double ratio = 9.8;
        int narrow = (int) ratio;  // 9 (ratio is still 9.8)
        int quot = 5 / 2;          // 2
        double exact = 5.0 / 2;    // 2.5
        System.out.println(wide + " " + narrow + " " + ratio + " " + quot + " " + exact);

        // Overflow and truncation in conversions
        System.out.println((byte) 200);           // -56
        System.out.println((int) 3000000000L);    // -1294967296
        System.out.println((int) 3.9);            // 3
        System.out.println((int) -2.7);           // -2
        System.out.println((int) 3.9e10);         // 2147483647
        System.out.println(Math.round(3.9));      // 4
        System.out.println(Math.round(-2.7));     // -3
        System.out.println(Math.round(3.9e10));   // 39000000000

        // Questions 9 and 12
        System.out.println((byte) 200 + " " + (byte) 130);          // -56 -126
        System.out.println((int) -2.7 + " " + Math.round(-2.7));    // -2 -3
    }
}

/* Expected output:
7.0 9 9.8 2 2.5
-56
-1294967296
3
-2
2147483647
4
-3
39000000000
-56 -126
-2 -3
*/
