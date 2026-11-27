/*
 * Declaring variables, initial values, updating and constants (Variables: "Declaration and Initial Value",
 * "Variables in Memory, Step by Step", "Primitive Types"; Practice Questions 1-4).
 * Expected: 21 and 87.5; then the primitive type examples. Lines that do not compile are shown as comments.
 */
public class VariablesInMemory {
    public static void main(String[] args) {
        int age;                  // declaration
        age = 20;                 // first assignment
        age = age + 1;            // update
        double avg = 82.5;        // declaration + assignment
        avg += 5;                 // compound assignment
        final int MAX = 100;      // constant
        // MAX = 200;             // compile error: reassigning a final variable
        System.out.println(age);
        System.out.println(avg);

        // Primitive types
        byte level = 7;
        int count = 42;
        long population = 8_000_000_000L;   // the L suffix is required (Question 2)
        float ratio = 1.5F;                 // float ratio = 1.5; does not compile (Question 4)
        double price = 19.90;
        char grade = 'A';
        boolean passed = true;
        System.out.println(level + " " + count + " " + population + " " + ratio + " " + price
                + " " + grade + " " + passed + " " + MAX);

        // Question 3: widening is automatic, narrowing does not compile
        long l = 5;
        double d = 'A';
        float f = 10;
        // int x = 5L;   // does not compile: possible lossy conversion from long to int
        System.out.println(l + " " + d + " " + f);

        // Question 1: identifier rules
        int totalScore = 1, _value = 2, $amount = 3;
        // int 1student = 4;   // does not compile: cannot start with a digit
        System.out.println(totalScore + _value + $amount);
    }
}

/* Expected output:
21
87.5
7 42 8000000000 1.5 19.9 A true 100
5 65.0 10.0
6
*/
