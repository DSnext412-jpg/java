class Concept48 {
    static long gcd(long a, long b) {
        a = Math.abs(a);
        b = Math.abs(b);
        return b == 0 ? a : gcd(b, a % b);
    }

    public static void main(String[] args) {
        long a = 1071, b = 462;
        System.out.println("GCD(" + a + ", " + b + ") = " + gcd(a, b));
    }
}
