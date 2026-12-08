class Concept7 {
    static boolean isArmstrong(int number) {
        if (number < 0) return false;
        int digits = String.valueOf(number).length();
        int remaining = number;
        long sum = 0;
        do {
            int digit = remaining % 10;
            sum += Math.pow(digit, digits);
            remaining /= 10;
        } while (remaining != 0);
        return sum == number;
    }

    public static void main(String[] args) {
        for (int n : new int[]{153, 370, 9474, 123}) {
            System.out.println(n + " is Armstrong: " + isArmstrong(n));
        }
    }
}
