class Concept41 {
    static double compoundInterest(double principal, double annualRatePercent, double years, int compoundsPerYear) {
        if (principal < 0 || annualRatePercent < 0 || years < 0 || compoundsPerYear <= 0) {
            throw new IllegalArgumentException("Invalid interest parameters");
        }
        double rate = annualRatePercent / 100.0;
        double amount = principal * Math.pow(1 + rate / compoundsPerYear, compoundsPerYear * years);
        return amount - principal;
    }

    public static void main(String[] args) {
        double interest = compoundInterest(10000, 5, 2, 4);
        System.out.printf("Compound interest (quarterly): %.2f%n", interest);
    }
}
