/*
 * The structure of a Java file: package -> import -> class (Getting Started with Java: "The Structure of a Java File";
 * Study Question 7). The examples are in the default package, so the package line is left as a comment;
 * if it were active, the file would sit in the school/ folder and run with "java school.Program". Expected: Hello
 */
// package school;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Scanner in = new Scanner("");   // an imported class can be used
        System.out.println("Hello");
        in.close();
    }
}

/* Expected output:
Hello
*/
