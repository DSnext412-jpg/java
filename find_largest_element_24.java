class Concept24 {
    static int findLargest(int[] values) {
        if (values == null || values.length == 0) {
            throw new IllegalArgumentException("Array must contain at least one element");
        }
        int largest = values[0];
        for (int i = 1; i < values.length; i++) {
            if (values[i] > largest) largest = values[i];
        }
        return largest;
    }

    public static void main(String[] args) {
        int[] values = {-20, -3, -50, -8};
        System.out.println("Largest element: " + findLargest(values));
    }
}
