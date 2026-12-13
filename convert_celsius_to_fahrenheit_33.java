class Concept33 {
    static double celsiusToFahrenheit(double celsius) {
        return celsius * 9.0 / 5.0 + 32.0;
    }

    public static void main(String[] args) {
        double celsius = 37.0;
        System.out.printf("%.2f C = %.2f F%n", celsius, celsiusToFahrenheit(celsius));
    }
}
