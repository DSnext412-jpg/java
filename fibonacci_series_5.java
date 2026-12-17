class Concept5 {
    static long[] fibonacciSeries(int count) {
        if (count < 0) throw new IllegalArgumentException("count must be non-negative");
        long[] series = new long[count];
        for (int i = 0; i < count; i++) {
            series[i] = i < 2 ? i : series[i - 1] + series[i - 2];
        }
        return series;
    }

    public static void main(String[] args) {
        System.out.println(java.util.Arrays.toString(fibonacciSeries(10)));
    }
}
