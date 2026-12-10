import java.time.YearMonth;

class Concept76 {
    static String calendar(int year, int month) {
        YearMonth yearMonth = YearMonth.of(year, month);
        StringBuilder result = new StringBuilder();
        result.append(String.format("      %s %d%n", yearMonth.getMonth(), year));
        result.append(" Mon Tue Wed Thu Fri Sat Sun%n");
        int leadingSpaces = yearMonth.atDay(1).getDayOfWeek().getValue() - 1;
        for (int i = 0; i < leadingSpaces; i++) result.append("    ");
        for (int day = 1; day <= yearMonth.lengthOfMonth(); day++) {
            result.append(String.format("%4d", day));
            if ((day + leadingSpaces) % 7 == 0 || day == yearMonth.lengthOfMonth()) result.append('\n');
        }
        return result.toString();
    }

    public static void main(String[] args) {
        System.out.print(calendar(2026, 12));
    }
}
