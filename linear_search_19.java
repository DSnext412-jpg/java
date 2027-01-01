class Concept19 {
    static int linearSearch(int[] values, int target) {
        if (values == null) return -1;
        for (int i = 0; i < values.length; i++) {
            if (values[i] == target) return i;
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] values = {8, 3, 12, 5, 20};
        int target = 5;
        int index = linearSearch(values, target);
        System.out.println(index >= 0 ? target + " found at index " + index : target + " not found");
    }
}
