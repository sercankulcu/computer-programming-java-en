/*
 * Sum of digits and number of digits (Algorithms Study Questions 16, 17, 18;
 * Flowcharts Study Questions 20). % 10 gives the last digit, / 10 drops the last digit.
 * 472 -> sum 13; 4096 -> 4 digits; for 0 the while loop gives 0, the do-while loop gives 1.
 */
public class DigitOperations {

    static int digitSum(int number) {
        int total = 0;
        while (number > 0) {
            int digit = number % 10;   // Question 16: the missing line
            total = total + digit;
            System.out.println("  digit = " + digit + ", total = " + total + ", number = " + (number / 10));
            number = number / 10;      // integer division
        }
        return total;
    }

    // I. test first (while)
    static int digitCountWhile(int number) {
        int count = 0;
        while (number > 0) {
            count = count + 1;
            number = number / 10;
        }
        return count;
    }

    // II. test last (do-while): the body runs at least once
    static int digitCountDoWhile(int number) {
        int count = 0;
        do {
            count = count + 1;
            number = number / 10;
        } while (number > 0);
        return count;
    }

    public static void main(String[] args) {
        System.out.println("digit sum for 472:");
        System.out.println("total = " + digitSum(472));   // 13
        System.out.println("digit sum for 1234:");
        System.out.println("total = " + digitSum(1234));  // 10

        System.out.println("4096: while " + digitCountWhile(4096) + ", do-while " + digitCountDoWhile(4096)); // 4 4
        System.out.println("0: while " + digitCountWhile(0) + ", do-while " + digitCountDoWhile(0));          // 0 1
    }
}

/* Expected output:
digit sum for 472:
  digit = 2, total = 2, number = 47
  digit = 7, total = 9, number = 4
  digit = 4, total = 13, number = 0
total = 13
digit sum for 1234:
  digit = 4, total = 4, number = 123
  digit = 3, total = 7, number = 12
  digit = 2, total = 9, number = 1
  digit = 1, total = 10, number = 0
total = 10
4096: while 4, do-while 4
0: while 0, do-while 1
*/
