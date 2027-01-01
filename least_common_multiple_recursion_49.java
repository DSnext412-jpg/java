class Concept49 {
    static long gcd(long a, long b) {
        a = Math.abs(a);
        b = Math.abs(b);
        return b == 0 ? a : gcd(b, a % b);
    }

    static long lcm(long a, long b) {
        if (a == 0 || b == 0) return 0;
        return Math.abs(a / gcd(a, b) * b);
    }

    public static void main(String[] args) {
        long a = 21, b = 6;
        System.out.println("LCM(" + a + ", " + b + ") = " + lcm(a, b));
    }
}
