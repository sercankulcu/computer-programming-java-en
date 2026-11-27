/*
 * Armstrong number (3 digits): is the sum of the cubes of the digits equal to the number? (Slide 28)
 * In addition, all Armstrong numbers between 100 and 999 are found without nested loops.
 * Expected output: true, then "153 370 371 407"
 */
public class ArmstrongNumber {

    public static void main(String[] args) {
        int num = 153;
        int rest = num, sum = 0;
        while (rest > 0) {
            int r = rest % 10;
            sum += r * r * r;   // 3 digits: cube
            rest /= 10;
        }
        System.out.println(sum == num);   // true

        for (int s = 100; s <= 999; s++) {
            int k = s, t = 0;
            while (k > 0) {
                int r = k % 10;
                t += r * r * r;
                k /= 10;
            }
            if (t == s) System.out.print(s + " ");
        }
        System.out.println();
    }
}

/* Expected output:
true
153 370 371 407
*/
