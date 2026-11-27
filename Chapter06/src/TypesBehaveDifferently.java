/*
 * Types behave differently: is + addition or concatenation? (Variables: "\"Result: \" + 2 + 3 Step by Step";
 * Practice Questions 31, 32). Expected: 5, 23, Result: 23, Result: 5; 1234; 2314, 323, 2312, 233, 232.
 */
public class TypesBehaveDifferently {
    public static void main(String[] args) {
        System.out.println(2 + 3);                 // 5
        System.out.println("2" + "3");             // 23
        System.out.println("Result: " + 2 + 3);    // Result: 23
        System.out.println("Result: " + (2 + 3));  // Result: 5

        // Question 31
        String number1 = "12";
        String number2 = "34";
        String joined = number1 + number2;
        System.out.println(joined);

        // Question 32
        String s1 = "23";
        String s2 = "14";
        System.out.println(s1 + s2);
        System.out.println(1 + 2 + s1);
        System.out.println(s1 + 1 + 2);
        System.out.println(s1 + (1 + 2));
        System.out.println(s1 + 1 * 2);
    }
}

/* Expected output:
5
23
Result: 23
Result: 5
1234
2314
323
2312
233
232
*/
