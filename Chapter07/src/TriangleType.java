/*
 * Triangle type: first the triangle inequality, then the type by a nested decision (Practice Question 21).
 * The same structure is used for the positive/negative/zero classification (Question 12) and the BMI (Question 36).
 * Expected output: Isosceles; positive negative zero; BMI 70/1.75^2 = 22.86 -> Normal
 */
public class TriangleType {

    public static void main(String[] args) {
        int a = 5, b = 5, c = 8;
        if (a + b > c && a + c > b && b + c > a) {
            if (a == b && b == c)
                System.out.println("Equilateral");
            else if (a == b || b == c || a == c)
                System.out.println("Isosceles");
            else
                System.out.println("Scalene");
        } else {
            System.out.println("Not a triangle");
        }

        // Question 12: positive, negative, zero
        int[] inputs = {7, -3, 0};
        for (int n : inputs) {
            if (n > 0)
                System.out.println("positive");
            else if (n < 0)
                System.out.println("negative");
            else
                System.out.println("zero");
        }

        // Question 36: body mass index
        double weight = 70, height = 1.75;
        double bmi = weight / (height * height);
        System.out.print("BMI = " + bmi + " -> ");
        if (bmi < 18.5)
            System.out.println("Underweight");
        else if (bmi < 25)
            System.out.println("Normal");
        else
            System.out.println("Overweight");
    }
}

/* Expected output:
Isosceles
positive
negative
zero
BMI = 22.857142857142858 -> Normal
*/
