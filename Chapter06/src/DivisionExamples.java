/*
 * 5 / 2 versus 5.0 / 2: integer and floating-point division (Variables: "5 / 2 versus 5.0 / 2";
 * Practice Questions 10, 11). Expected: 2, 2.5, 2.5, 2.5, 2.0, 1; and 6, 6, 1, 6.5, 6.5, 6.0.
 */
public class DivisionExamples {
    public static void main(String[] args) {
        System.out.println(5 / 2);
        System.out.println(5.0 / 2);
        System.out.println(5 / 2.0);
        System.out.println((double) 5 / 2);
        System.out.println((double) (5 / 2));   // casting after the operation does not recover the fraction
        System.out.println(5 % 2);

        // Question 10
        int a = 13;
        int b = 2;
        int result = a / b;
        System.out.println(result);

        // Question 11
        System.out.println(a / b);
        System.out.println(a % b);
        System.out.println(a / 2.0);
        System.out.println((double) a / b);
        System.out.println((double) (a / b));
    }
}

/* Expected output:
2
2.5
2.5
2.5
2.0
1
6
6
1
6.5
6.5
6.0
*/
