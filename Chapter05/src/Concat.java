/*
 * Left-to-right concatenation and precedence (Getting Started with Java Study Question 18; exercise 6).
 * Expected: 3345, Total: 23, Total: 5, 6=6; and 8 / 5 + 3.
 */
public class Concat {
    public static void main(String[] args) {
        System.out.println(1 + 2 + "3" + 4 + 5);
        System.out.println("Total: " + 2 + 3);
        System.out.println("Total: " + (2 + 3));
        System.out.println(2 * 3 + "=" + 2 * 3);

        // Exercise: the sum of numbers and text inside quotes
        System.out.println(5 + 3);
        System.out.println("5 + 3");
    }
}

/* Expected output:
3345
Total: 23
Total: 5
6=6
8
5 + 3
*/
