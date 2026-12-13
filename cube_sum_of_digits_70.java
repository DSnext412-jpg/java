class Concept70 {
    static long cubeSumOfDigits(int number) {
        long n = Math.abs((long) number);
        long sum = 0;
        do {
            int digit = (int) (n % 10);
            sum += digit * digit * digit;
            n /= 10;
        } while (n != 0);
        return sum;
    }

    public static void main(String[] args) {
        int number = 153;
        System.out.println("Sum of cubed digits of " + number + ": " + cubeSumOfDigits(number));
    }
}
