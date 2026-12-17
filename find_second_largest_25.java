import java.util.Arrays;

class Concept25 {
    static Integer findSecondLargest(int[] values) {
        Integer largest = null, second = null;
        for (int value : values) {
            if (largest != null && value == largest) continue;
            if (largest == null || value > largest) {
                second = largest;
                largest = value;
            } else if (second == null || value > second) {
                second = value;
            }
        }
        return second;
    }

    public static void main(String[] args) {
        int[] values = {12, 35, 35, 1, 10, 34};
        Integer second = findSecondLargest(values);
        System.out.println(Arrays.toString(values));
        System.out.println(second == null ? "No distinct second largest value" : "Second largest: " + second);
    }
}
