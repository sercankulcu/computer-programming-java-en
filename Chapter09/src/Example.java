/*
 * A non-static method (Slide 9, Practice Question 4): the static main cannot call the
 * non-static greet() directly without an object -> compile error:
 * "non-static method greet() cannot be referenced from a static context".
 * Two fixes are shown. Expected output: "Hello" twice
 */
public class Example {

    void greet() {
        System.out.println("Hello");
    }

    static void greetStatic() {
        System.out.println("Hello");
    }

    public static void main(String[] args) {
        // greet();              // ERROR: non-static method from a static context

        new Example().greet();   // fix 1: create an object
        greetStatic();           // fix 2: make the method static
    }
}

/* Expected output:
Hello
Hello
*/
