class Concept73 {
    static boolean isLeapYear(int year) {
        return year % 400 == 0 || (year % 4 == 0 && year % 100 != 0);
    }

    public static void main(String[] args) {
        for (int year : new int[]{1900, 2000, 2024, 2026}) {
            System.out.println(year + " is leap year: " + isLeapYear(year));
        }
    }
}
