/*
 * Odd or even: even if num % 2 == 0 (Slides 29-30).
 * Practice Question 33: for a negative odd number % 2 gives -1; the test "% 2 == 1" is wrong,
 * "% 2 != 0" is correct. Expected output: 17 Odd, -4 Even; then -1 false true true false
 */
public class OddEven {

    public static void main(String[] args) {
        int[] numbers = {17, -4};
        for (int num : numbers) {
            System.out.print(num + " -> ");
            if (num % 2 == 0)
                System.out.println("Even");
            else
                System.out.println("Odd");
        }

        // Question 33: the % 2 == 1 trap
        int a = -7, b = 7, c = -4;
        System.out.println(a % 2);         // -1
        System.out.println(a % 2 == 1);    // false (wrong test!)
        System.out.println(a % 2 != 0);    // true
        System.out.println(b % 2 == 1);    // true
        System.out.println(c % 2 != 0);    // false
    }
}

/* Expected output:
17 -> Odd
-4 -> Even
-1
false
true
true
false
*/
