/*
 * The for loop: initialization; condition; update (Slides 4-5, Practice Questions 1-6).
 * The sum accumulator starts at 0; the condition is checked n + 1 times, the body runs n times.
 * Questions 13-14: tracing result *= count.
 * Expected output: 10, 28, "2 5 8", "----", 25, 15, "6 36 216", "12 72 432"
 */
public class ForLoop {

    public static void main(String[] args) {
        int n = 4;
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += i;
        }
        System.out.println(sum);                 // 10

        // Question 2: sum of 1..7
        sum = 0;
        for (int i = 1; i <= 7; i++) {
            sum += i;
        }
        System.out.println(sum);                 // 28

        // Question 3: counting with step 3
        for (int i = 2; i <= 10; i += 3) {
            System.out.print(i + " ");           // 2 5 8
        }
        System.out.println();

        // Question 4: i < 5 -> 4 rounds
        for (int i = 1; i < 5; i++)
        {
            System.out.print("-");               // ----
        }
        System.out.println();

        // Questions 5 and 6: x += i, different starting value
        int x = 10;
        for (int i = 1; i <= 5; i++) {
            x += i;
        }
        System.out.println(x);                   // 25
        x = 0;
        for (int i = 1; i <= 5; i++) {
            x += i;
        }
        System.out.println(x);                   // 15

        function();    // 6 36 216
        function2();   // 12 72 432
    }

    // Question 13: i = 3, 4, 5 -> 3 rounds; the result is multiplied by 6 each round
    // (on the slide it is a non-static "void function()"; made static so main can call it)
    static void function() {
        int result = 1;
        int count = 6;
        for (int i = 3; i < count; i++) {
            result *= count;
            System.out.print(result + " ");
        }
        System.out.println();
    }

    // Question 14: if result starts at 2
    static void function2() {
        int result = 2;
        int count = 6;
        for (int i = 3; i < count; i++) {
            result *= count;
            System.out.print(result + " ");
        }
        System.out.println();
    }
}

/* Expected output:
10
28
2 5 8
----
25
15
6 36 216
12 72 432
*/
