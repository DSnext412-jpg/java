import java.util.Arrays;

class Concept23 {
    static void insertionSort(int[] values) {
        for (int i = 1; i < values.length; i++) {
            int current = values[i];
            int j = i - 1;
            while (j >= 0 && values[j] > current) {
                values[j + 1] = values[j];
                j--;
            }
            values[j + 1] = current;
        }
    }

    public static void main(String[] args) {
        int[] values = {9, 5, 1, 4, 3};
        insertionSort(values);
        System.out.println("Insertion sort: " + Arrays.toString(values));
    }
}
