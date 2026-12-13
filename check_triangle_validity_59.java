class Concept59 {
    static boolean isValidTriangle(double a, double b, double c) {
        return a > 0 && b > 0 && c > 0
                && a + b > c && a + c > b && b + c > a;
    }

    public static void main(String[] args) {
        double[][] examples = {{3, 4, 5}, {1, 2, 3}, {0, 4, 5}};
        for (double[] sides : examples) {
            System.out.println(java.util.Arrays.toString(sides) + " valid: "
                    + isValidTriangle(sides[0], sides[1], sides[2]));
        }
    }
}
