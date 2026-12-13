class Concept72 {
    static boolean isStrong(int number) {
        if (number < 0) return false;
        int[] factorials = {1, 1, 2, 6, 24, 120, 720, 5040, 40320, 362880};
        int remaining = number;
        int sum = 0;
        do {
            sum += factorials[remaining % 10];
            remaining /= 10;
        } while (remaining != 0);
        return sum == number;
    }

    public static void main(String[] args) {
        for (int n : new int[]{1, 2, 145, 123}) {
            System.out.println(n + " is strong: " + isStrong(n));
        }
    }
}
