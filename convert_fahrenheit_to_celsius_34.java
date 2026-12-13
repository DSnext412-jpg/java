class Concept34 {
    static double fahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32.0) * 5.0 / 9.0;
    }

    public static void main(String[] args) {
        double fahrenheit = 98.6;
        System.out.printf("%.2f F = %.2f C%n", fahrenheit, fahrenheitToCelsius(fahrenheit));
    }
}
