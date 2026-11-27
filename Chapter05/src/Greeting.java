/*
 * The difference between print and println (Getting Started with Java: "Code Tracing: print and println").
 * print adds no line ending, println does. Expected: "Hello World" and "Java" on the line below.
 */
public class Greeting {
    public static void main(String[] args) {
        System.out.print("Hello ");
        System.out.println("World");
        System.out.println("Java");
    }
}

/* Expected output:
Hello World
Java
*/
