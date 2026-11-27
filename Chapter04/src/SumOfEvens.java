/*
 * Sum of the even numbers from 1 to n (Algorithms Study Question 19 and exercise).
 * n = 10 -> 30 (with a trace table), n = 7 -> 12, n = 0 -> 0 (the loop never runs).
 */
public class SumOfEvens {

    static int evenSum(int n, boolean trace) {
        int sum = 0;
        int i = 2;
        if (trace) System.out.println("start: i = " + i + ", sum = " + sum);
        int round = 1;
        while (i <= n) {
            sum = sum + i;
            i = i + 2;
            if (trace) System.out.println("round " + round++ + ": i = " + i + ", sum = " + sum);
        }
        return sum;
    }

    public static void main(String[] args) {
        System.out.println("n = 10 -> " + evenSum(10, true));   // 30
        System.out.println("n = 7 -> " + evenSum(7, false));    // 12
        System.out.println("n = 0 -> " + evenSum(0, false));    // 0
    }
}

/* Expected output:
start: i = 2, sum = 0
round 1: i = 4, sum = 2
round 2: i = 6, sum = 6
round 3: i = 8, sum = 12
round 4: i = 10, sum = 20
round 5: i = 12, sum = 30
n = 10 -> 30
n = 7 -> 12
n = 0 -> 0
*/
