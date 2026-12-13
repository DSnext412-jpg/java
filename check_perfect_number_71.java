class Concept71 {
    static boolean isPerfect(int number) {
        if (number < 2) return false;
        int divisorSum = 1;
        for (int divisor = 2; divisor <= number / divisor; divisor++) {
            if (number % divisor == 0) {
                divisorSum += divisor;
                int pairedDivisor = number / divisor;
                if (pairedDivisor != divisor) divisorSum += pairedDivisor;
            }
        }
        return divisorSum == number;
    }

    public static void main(String[] args) {
        for (int n : new int[]{6, 28, 12, 496}) {
            System.out.println(n + " is perfect: " + isPerfect(n));
        }
    }
}
