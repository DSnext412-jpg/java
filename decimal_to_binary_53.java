class Concept53 {
    static String toBinary(int number) {
        if (number < 0) throw new IllegalArgumentException("Enter a non-negative integer");
        if (number == 0) return "0";
        StringBuilder binary = new StringBuilder();
        while (number > 0) {
            binary.append(number % 2);
            number /= 2;
        }
        return binary.reverse().toString();
    }

    public static void main(String[] args) {
        int number = 45;
        System.out.println(number + " in binary = " + toBinary(number));
    }
}
