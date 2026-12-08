class Concept20 {
    static int binarySearch(int[] sortedValues, int target) {
        int low = 0, high = sortedValues.length - 1;
        while (low <= high) {
            int middle = low + (high - low) / 2;
            if (sortedValues[middle] == target) return middle;
            if (sortedValues[middle] < target) low = middle + 1;
            else high = middle - 1;
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] values = {2, 5, 8, 12, 16, 23, 38};
        int target = 16;
        int index = binarySearch(values, target);
        System.out.println(index >= 0 ? target + " found at index " + index : target + " not found");
    }
}
