/*
 * Escape sequence questions (Getting Started with Java Study Questions 10, 11, 12, 13).
 * \\ is a single backslash, "A\\nB" prints A\nB on one line, "\\t" appears as the text \t.
 * "C:\new" is not a path: \n is a newline; "C:\data" does not compile (illegal escape character); correct: "C:\\data".
 */
public class EscapeSequences {
    public static void main(String[] args) {
        // Question 10
        System.out.println("Name\tGrade");
        System.out.println("C:\\docs\\java");
        System.out.println("\"Hello\"");
        System.out.print("1\n2\n");

        // Question 11: \\ is one backslash, n is an ordinary letter
        System.out.println("A\\nB");       // A\nB

        // Question 12
        System.out.print("x\ty\n1\t2");
        System.out.println("\\t");         // 1       2\t

        // Question 13: the line below does not compile -> error: illegal escape character
        // System.out.println("File: C:\data");
        System.out.println("File: C:\\data");   // File: C:\data
    }
}

/* Expected output:
Name	Grade
C:\docs\java
"Hello"
1
2
A\nB
x	y
1	2\t
File: C:\data
*/
