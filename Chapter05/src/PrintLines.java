/*
 * print, println and println() without an argument (Getting Started with Java Study Question 8).
 * 6 calls, 3 lines of output. Expected: "Course: Java", "12", "End".
 */
public class PrintLines {
    public static void main(String[] args) {
        System.out.print("Course: ");
        System.out.println("Java");
        System.out.print("1");
        System.out.print("2");
        System.out.println();   // only ends the line
        System.out.println("End");
    }
}

/* Expected output:
Course: Java
12
End
*/
