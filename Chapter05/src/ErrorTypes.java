/*
 * Kinds of errors: syntax, type, run-time, logic (Getting Started with Java: "Error Types with Examples";
 * Study Questions 19, 25, 26, 28, 31). Compile errors are shown as comments;
 * division by zero is caught with try/catch ("/ by zero"); a + b / 2 -> 115 (expected 80).
 */
public class ErrorTypes {
    public static void main(String[] args) {
        // Error 1 - syntax error (does not compile):  error: ';' expected
        //     System.out.println("Hello")
        // Error 2 - type error (does not compile):  error: incompatible types: String cannot be converted to int
        //     int number = "42";
        // Question 19:  system.out.println("x");  -> error: package system does not exist
        // Question 26:  System.out.printn("y");   -> error: cannot find symbol (method printn(String))

        // Error 3 / Question 31 - run-time error: it compiles, but throws an exception when it runs
        System.out.println("Start");
        int x = 10, y = 0;
        try {
            System.out.println(x / y);
            System.out.println("Done");   // never runs
        } catch (ArithmeticException e) {
            System.out.println("java.lang.ArithmeticException: " + e.getMessage());
        }

        // Error 4 - logic error: there is no error message but the result is wrong
        int a = 70, b = 90;
        System.out.println(a + b / 2);     // 115 (/ comes first: 70 + 45)
        System.out.println((a + b) / 2);   // 80 (the fix)
    }
}

/* Expected output:
Start
java.lang.ArithmeticException: / by zero
115
80
*/
