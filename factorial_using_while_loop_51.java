import java.math.BigInteger;

class Concept51 {
    static BigInteger factorial(int n) {
        if (n < 0) throw new IllegalArgumentException("n must be non-negative");
        BigInteger result = BigInteger.ONE;
        int current = 2;
        while (current <= n) {
            result = result.multiply(BigInteger.valueOf(current));
            current++;
        }
        return result;
    }

    public static void main(String[] args) {
        int n = 15;
        System.out.println(n + "! = " + factorial(n));
    }
}
