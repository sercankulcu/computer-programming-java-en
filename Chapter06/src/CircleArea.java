/*
 * Area and circumference of a circle (Variables: "Area and Circumference of a Circle: r = 2.5").
 * Math.PI is a ready-made constant; %.2f rounds to two decimals. Expected: "Area: 19.63", "Circ: 15.71".
 */
public class CircleArea {
    public static void main(String[] args) {
        double r = 2.5;
        double area = Math.PI * r * r;
        double circ = 2 * Math.PI * r;
        System.out.println(area + " " + circ);   // unrounded values
        System.out.printf("Area: %.2f%n", area);
        System.out.printf("Circ: %.2f%n", circ);
    }
}

/* Expected output:
19.634954084936208 15.707963267948966
Area: 19.63
Circ: 15.71
*/
