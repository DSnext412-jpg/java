class Concept54 {
    static long toDecimal(String binary) {
        if (binary == null || binary.isEmpty()) throw new IllegalArgumentException("Binary value cannot be empty");
        long decimal = 0;
        for (char digit : binary.toCharArray()) {
            if (digit != '0' && digit != '1') throw new IllegalArgumentException("Invalid binary digit: " + digit);
            decimal = decimal * 2 + (digit - '0');
        }
        return decimal;
    }

    public static void main(String[] args) {
        String binary = "101101";
        System.out.println(binary + " in decimal = " + toDecimal(binary));
    }
}
