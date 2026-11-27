/*
 * Basic programming constructs: loop, array and function (Introduction to Programming Study Questions
 * 17, 22, 23, 25, 26). Expected: 9 (odd numbers 1+3+5), 10, "7 4 1 -2 done",
 * array: 15 / 27 / 5, square(3) + square(4) = 25.
 */
public class BasicConstructs {

    // function square(x): return x * x
    static int square(int x) {
        return x * x;
    }

    public static void main(String[] args) {
        // Question 17: s = 0, i = 1; while i <= 5: s = s + i, i = i + 2
        int s = 0, i = 1;
        while (i <= 5) {
            s = s + i;
            i = i + 2;
        }
        System.out.println(s);   // 9

        // Question 22: repeated addition
        int total = 0;
        i = 1;
        while (i <= 4) {
            total = total + i;
            i = i + 1;
        }
        System.out.println(total);   // 10

        // Question 23: the condition is checked at the start of the round; -2 is printed too
        int counter = 10;
        while (counter > 0) {
            counter = counter - 3;
            System.out.print(counter + " ");
        }
        System.out.println("done");

        // Question 25: indexes start at 0
        int[] arr = {4, 8, 15, 16, 23};
        System.out.println(arr[2]);             // 15
        System.out.println(arr[0] + arr[4]);    // 27
        System.out.println(arr.length);         // 5

        // Question 26: the function is called twice
        int a = square(3);
        int b = square(4);
        System.out.println(a + b);   // 25
    }
}

/* Expected output:
9
10
7 4 1 -2 done
15
27
5
25
*/
