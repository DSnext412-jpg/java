class Concept57 {
    static double area(double a, double b, double c) {
        if (!isValid(a, b, c)) throw new IllegalArgumentException("Invalid triangle sides");
        double semiPerimeter = (a + b + c) / 2.0;
        return Math.sqrt(semiPerimeter * (semiPerimeter - a) * (semiPerimeter - b) * (semiPerimeter - c));
    }

    private static boolean isValid(double a, double b, double c) {
        return a > 0 && b > 0 && c > 0 && a + b > c && a + c > b && b + c > a;
    }

    public static void main(String[] args) {
        System.out.printf("Area of 3-4-5 triangle: %.2f%n", area(3, 4, 5));
    }
}
