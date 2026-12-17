import java.math.BigInteger;

class Concept46 {
    static BigInteger factorial(int n) {
        if (n < 0) throw new IllegalArgumentException("n must be non-negative");
        if (n <= 1) return BigInteger.ONE;
        return BigInteger.valueOf(n).multiply(factorial(n - 1));
    }

    public static void main(String[] args) {
        int n = 12;
        System.out.println(n + "! = " + factorial(n));
    }
}
