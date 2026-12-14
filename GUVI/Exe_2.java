public class Exe_2 {
    public static  void main(String[] args) {
        // Find the diameter, circumference and area of circle
        double radius = 12;
        final double PI = 3.14;
        double diameter = 2 * radius;
        double circumference = 2 * PI * radius;
        double area = PI * radius * radius;

        System.out.println("Diameter: " + diameter);
        System.out.println("Circumference: " + circumference);
        System.out.println("Area: " + area);
    }
}