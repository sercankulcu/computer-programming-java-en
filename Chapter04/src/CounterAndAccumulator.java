/*
 * Counter and accumulator (Flowcharts: "Counter and Accumulator"; Study Question 18).
 * Three numbers (4, 7, 2) are read and added -> 13. Reading until zero is entered (5, 8, -2, 0) -> 11 3:
 * the end marker 0 is not added to the total or the counter. The inputs are read from a fixed string.
 */
import java.util.Scanner;

public class CounterAndAccumulator {
    public static void main(String[] args) {
        Scanner in = new Scanner("4 7 2");
        int count = 0, sum = 0;
        while (count < 3) {
            int x = in.nextInt();
            sum = sum + x;           // accumulator
            count = count + 1;       // counter
            System.out.println("round " + count + ": x = " + x + ", count = " + count + ", sum = " + sum);
        }
        System.out.println(sum);     // 13

        // Question 18: read until 0 is entered; print the sum and how many numbers were entered
        in = new Scanner("5 8 -2 0");
        sum = 0;
        count = 0;
        int x = in.nextInt();
        while (x != 0) {
            sum = sum + x;
            count = count + 1;
            x = in.nextInt();        // the returning arrow goes back to the read box
        }
        System.out.println(sum + " " + count);   // 11 3
    }
}

/* Expected output:
round 1: x = 4, count = 1, sum = 4
round 2: x = 7, count = 2, sum = 11
round 3: x = 2, count = 3, sum = 13
13
11 3
*/
