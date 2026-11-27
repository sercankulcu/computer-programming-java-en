/*
 * Compound assignment and the hidden conversion (Variables: "Assignment and Updating", "Compound Assignment
 * Hides a Conversion"; Practice Questions 14-17). Expected: 70, "15 8", 50, "12 8 2 2", "-126 9".
 * b = b + 5; does not compile (int -> byte), while b += 5 means b = (byte)(b + 5).
 */
public class CompoundAssignment {
    public static void main(String[] args) {
        int total = 50, price = 20;
        total += price;               // total = total + price
        System.out.println(total);    // 70

        byte b = 10;
        b += 5;
        int i = 5;
        i += 3.7;                     // i = (int)(5 + 3.7) = 8
        // b = b + 5;   // does not compile: int -> byte
        System.out.println(b + " " + i);

        // Question 14: the right-hand side is evaluated completely first
        int j = 5;
        j *= 3 + 7;
        System.out.println(j);        // 50

        // Question 15
        int a = 4;
        a += a * 2;
        System.out.print(a + " ");
        a -= 3 + 1;
        System.out.print(a + " ");
        a /= 2 + 1;
        System.out.print(a + " ");
        a %= 3;
        System.out.println(a);        // 12 8 2 2

        // Question 17
        byte b2 = 120;
        b2 += 10;
        int k = 7;
        k += 2.9;
        System.out.println(b2 + " " + k);   // -126 9
    }
}

/* Expected output:
70
15 8
50
12 8 2 2
-126 9
*/
