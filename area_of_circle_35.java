class Concept35 {
    static double area(double radius) {
        if (radius < 0) throw new IllegalArgumentException("Radius cannot be negative");
        return Math.PI * radius * radius;
    }

    public static void main(String[] args) {
        double radius = 5.0;
        System.out.printf("Area of circle with radius %.1f = %.4f%n", radius, area(radius));
    }
}
