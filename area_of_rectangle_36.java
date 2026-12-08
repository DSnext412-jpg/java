class Concept36 {
    static double area(double length, double width) {
        if (length < 0 || width < 0) throw new IllegalArgumentException("Dimensions cannot be negative");
        return length * width;
    }

    public static void main(String[] args) {
        double length = 8.0, width = 4.5;
        System.out.println("Rectangle area: " + area(length, width));
    }
}
