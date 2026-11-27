/*
 * The escape sequences \t, \", \n (Getting Started with Java: "Code Tracing: Escape Sequences").
 * \t jumps to the next tab stop (column 8); \" prints a quote without ending the text.
 * Expected: "Name    Grade", "Ali     85", "\"Java\" rocks", "Line 1", "Line 2".
 */
public class Escape {
    public static void main(String[] args) {
        System.out.println("Name\tGrade");
        System.out.println("Ali\t85");
        System.out.println("\"Java\" rocks");
        System.out.print("Line 1\nLine 2\n");
    }
}

/* Expected output:
Name	Grade
Ali	85
"Java" rocks
Line 1
Line 2
*/
