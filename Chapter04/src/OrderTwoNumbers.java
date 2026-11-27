/*
 * Order two numbers (Algorithms: "Example: Ordering Two Numbers", Study Questions 3 and 4).
 * swap with a temporary variable: a = 7, b = 3 -> 3 7; a = 2, b = 9 -> no swap, 2 9.
 * The faulty swap without a temporary gives 3 3; three numbers (9, 2, 5) become 2 5 9 with the steps a-b, b-c, a-b.
 */
public class OrderTwoNumbers {

    // read a, b / if a > b swap using temp / print a, b
    static void order(int a, int b) {
        if (a > b) {
            int temp = a;   // so the old value of a is not lost
            a = b;
            b = temp;
        }
        System.out.println(a + " " + b);
    }

    // Question 3: without a temporary variable the first assignment erases the old value of a
    static void withoutTemp(int a, int b) {
        if (a > b) {
            a = b;
            b = a;
        }
        System.out.println(a + " " + b);
    }

    // Question 4 / Exercise: the two-number ordering step is applied three times (a-b, b-c, a-b)
    static void orderThree(int a, int b, int c) {
        int temp;
        if (a > b) { temp = a; a = b; b = temp; }
        if (b > c) { temp = b; b = c; c = temp; }
        if (a > b) { temp = a; a = b; b = temp; }
        System.out.println(a + " " + b + " " + c);
    }

    public static void main(String[] args) {
        order(7, 3);            // 3 7
        order(2, 9);            // 2 9 (condition false, the swap is skipped)
        order(5, 5);            // 5 5 (no change needed for equal values)
        withoutTemp(7, 3);      // 3 3 (wrong)
        orderThree(9, 2, 5);    // 2 5 9
    }
}

/* Expected output:
3 7
2 9
5 5
3 3
2 5 9
*/
