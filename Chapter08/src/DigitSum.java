/*
 * Sum of digits: rest % 10 gives the last digit, rest / 10 drops it (Slides 25-26,
 * Practice Question 38 - the missing line: int digit = num % 10;).
 * Expected output: 14, then digitSum(-4096) = 19
 */
public class DigitSum {

    // Question 38: the missing line is filled in
    static int digitSum(int num) {
        num = Math.abs(num);
        int sum = 0;
        while (num > 0) {
            int digit = num % 10;      // the missing line
            sum += digit;
            num /= 10;
        }
        return sum;
    }

    public static void main(String[] args) {
        int num = 725;
        long rest = num;
        if (rest < 0) rest = -rest;
        int sum = 0;
        while (rest > 0) {
            sum += (int) (rest % 10);
            rest /= 10;
        }
        System.out.println(sum);    // 7 + 2 + 5 = 14

        System.out.println("digitSum(-4096) = " + digitSum(-4096));   // 19
    }
}

/* Expected output:
14
digitSum(-4096) = 19
*/
