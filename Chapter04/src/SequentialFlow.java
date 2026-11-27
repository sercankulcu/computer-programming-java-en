/*
 * Sequential flow: no branching and no repetition, every box runs once (Flowcharts: "Sequential Flow";
 * Study Questions 5, 6, 7). a = 4, b = 7 -> sum 11; a = 3 -> 15 9 6;
 * swap without a temporary variable (4, 7) -> 7 4; min = 135 -> 2 15.
 */
import java.util.Scanner;

public class SequentialFlow {
    public static void main(String[] args) {
        // The inputs are read from a fixed string instead of the keyboard
        Scanner in = new Scanner("4 7");
        int a = in.nextInt();       // read the value of a
        int b = in.nextInt();       // read the value of b
        int sum = a + b;
        System.out.println(sum);    // 11

        // Question 6: a = 3
        a = 3;
        b = a * a;
        int c = b - a;
        a = c + b;
        System.out.println(a + " " + b + " " + c);   // 15 9 6

        // Question 5: swap with addition, without a temporary variable
        a = 4;
        b = 7;
        a = a + b;   // 11
        b = a - b;   // 4
        a = a - b;   // 7
        System.out.println(a + " " + b);             // 7 4

        // Question 7: convert minutes to hours (/ is integer division, % the remainder)
        int min = 135;
        int hours = min / 60;
        int rest = min % 60;
        System.out.println(hours + " " + rest);      // 2 15
    }
}

/* Expected output:
11
15 9 6
7 4
2 15
*/
