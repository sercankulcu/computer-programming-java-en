/*
 * Integer division and the average mistake (Getting Started with Java Study Questions 29 and 30).
 * 13 / 2 -> 6 (the fraction is dropped); a + b / 2 -> 100 (logic error), (a + b) / 2 -> 70.
 */
public class Average {
    public static void main(String[] args) {
        // Question 29
        int a1 = 13;
        int b1 = 2;
        int result = a1 / b1;
        System.out.println(result);      // 6
        System.out.println(13 / 2.0);    // 6.5: one operand has a decimal point

        // Question 30
        int a = 60, b = 80;
        System.out.println(a + b / 2);   // 100
        System.out.println((a + b) / 2); // 70
    }
}

/* Expected output:
6
6.5
100
70
*/
