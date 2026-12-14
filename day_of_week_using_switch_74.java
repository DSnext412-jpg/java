class Concept74 {
    static String dayName(int dayNumber) {
        switch (dayNumber) {
            case 1: return "Monday";
            case 2: return "Tuesday";
            case 3: return "Wednesday";
            case 4: return "Thursday";
            case 5: return "Friday";
            case 6: return "Saturday";
            case 7: return "Sunday";
            default: throw new IllegalArgumentException("Day number must be from 1 to 7");
        }
    }

    public static void main(String[] args) {
        for (int day = 1; day <= 7; day++) {
            System.out.println(day + " -> " + dayName(day));
        }
    }
}
