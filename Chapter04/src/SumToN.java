/*
 * Sum from 1 to n: from the flowchart to Java code (Flowcharts: "Example: Sum from 1 to n",
 * "From Flowchart to Java Code"; Study Questions 19 and 29). n = 3 -> 6, n = 4 -> 10;
 * test inputs 0, 1, 5 -> 0, 1, 15. If the product accumulator starts at 0, n = 4 gives 0 (1 gives 24).
 */
public class SumToN {

    static int sum(int n) {
        int sum = 0, i = 1;
        while (i <= n) {
            sum = sum + i;
            i = i + 1;
        }
        return sum;
    }

    static int product(int n, int start) {
        int product = start, i = 1;
        while (i <= n) {
            product = product * i;
            i = i + 1;
        }
        return product;
    }

    public static void main(String[] args) {
        // The code on the slide: the input is a constant
        int n = 3;
        int sum = 0, i = 1;
        while (i <= n) {
            sum = sum + i;
            i = i + 1;
        }
        System.out.println(sum);   // 6

        System.out.println("n = 4 -> " + sum(4) + " (formula n(n+1)/2 = " + 4 * 5 / 2 + ")");

        // Question 29: the loop runs zero, one and many times
        int[] tests = {0, 1, 5};
        for (int t : tests)
            System.out.println("n = " + t + " -> " + sum(t));

        // Question 19: the start value for a product must be 1
        System.out.println("product = 0 with n = 4 -> " + product(4, 0));   // 0
        System.out.println("product = 1 with n = 4 -> " + product(4, 1));   // 24
    }
}

/* Expected output:
6
n = 4 -> 10 (formula n(n+1)/2 = 10)
n = 0 -> 0
n = 1 -> 1
n = 5 -> 15
product = 0 with n = 4 -> 0
product = 1 with n = 4 -> 24
*/
