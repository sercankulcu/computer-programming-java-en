/*
 * Reading with a sentinel value: when 0 arrives, the while (true) loop ends with break (Slide 40).
 * The numbers are read from a fixed string instead of the keyboard.
 * Expected output: Sum: 18 (5 + 8 - 2 + 7)
 */
import java.util.Scanner;

public class SentinelValue {

    public static void main(String[] args) {
        Scanner sc = new Scanner("5 8 -2 7 0 99");   // nothing after the 0 is read
        int sum = 0;
        while (true) {
            int num = sc.nextInt();
            if (num == 0) break;
            sum += num;
        }
        System.out.println("Sum: " + sum);
        sc.close();
    }
}

/* Expected output:
Sum: 18
*/
