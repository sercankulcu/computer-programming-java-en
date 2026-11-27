/*
 * Number or string? The two meanings of the + operator (Getting Started with Java Study Questions 15, 16, 17).
 * If one operand is a String, + concatenates; evaluation goes from left to right.
 * Expected: 8, 5 + 3, 53, 85, 553 / 2314 / 1234, 46, 1212, 4612, 121234.
 */
public class StringConcat {
    public static void main(String[] args) {
        // Question 15
        System.out.println(5 + 3);
        System.out.println("5 + 3");
        System.out.println("5" + 3);
        System.out.println(5 + 3 + "5");
        System.out.println("5" + 5 + 3);

        // Question 16: two Strings are joined, not added
        String number1 = "23";
        String number2 = "14";
        String total = number1 + number2;
        System.out.println(total);   // 2314

        // Question 17
        String s1 = "12";
        String s2 = "34";
        int a = 12, b = 34;
        System.out.println(s1 + s2);
        System.out.println(a + b);
        System.out.println(s1 + a);
        System.out.println(a + b + s1);
        System.out.println(s1 + a + b);
    }
}

/* Expected output:
8
5 + 3
53
85
553
2314
1234
46
1212
4612
121234
*/
