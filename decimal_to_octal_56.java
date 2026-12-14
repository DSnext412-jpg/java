class Concept56 {
    static String toOctal(int number) {
        if (number < 0) throw new IllegalArgumentException("Enter a non-negative integer");
        if (number == 0) return "0";
        StringBuilder octal = new StringBuilder();
        while (number > 0) {
            octal.append(number % 8);
            number /= 8;
        }
        return octal.reverse().toString();
    }

    public static void main(String[] args) {
        int number = 111;
        System.out.println(number + " in octal = " + toOctal(number));
    }
}
