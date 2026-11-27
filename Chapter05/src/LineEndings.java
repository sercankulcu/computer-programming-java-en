/*
 * Line endings: print, println and \n (Getting Started with Java Study Question 9).
 * Expected 4 lines: "AB", "CD", an empty line, "E" (no line ending at the end in the question).
 */
public class LineEndings {
    public static void main(String[] args) {
        System.out.print("A");
        System.out.println("B");
        System.out.print("C");
        System.out.print("D\n");
        System.out.println();
        System.out.print("E");
        System.out.println();   // added so the console ends cleanly (not in the question)
    }
}

/* Expected output:
AB
CD

E
*/
