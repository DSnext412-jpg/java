import java.util.Arrays;

class Concept66 {
    static long countInversions(int[] values) {
        if (values.length < 2) return 0;
        return sortAndCount(values.clone(), new int[values.length], 0, values.length - 1);
    }

    private static long sortAndCount(int[] values, int[] buffer, int left, int right) {
        if (left >= right) return 0;
        int middle = left + (right - left) / 2;
        long count = sortAndCount(values, buffer, left, middle)
                + sortAndCount(values, buffer, middle + 1, right);
        int i = left, j = middle + 1, k = left;
        while (i <= middle && j <= right) {
            if (values[i] <= values[j]) buffer[k++] = values[i++];
            else {
                buffer[k++] = values[j++];
                count += middle - i + 1;
            }
        }
        while (i <= middle) buffer[k++] = values[i++];
        while (j <= right) buffer[k++] = values[j++];
        for (i = left; i <= right; i++) values[i] = buffer[i];
        return count;
    }

    public static void main(String[] args) {
        int[] values = {2, 4, 1, 3, 5};
        System.out.println(Arrays.toString(values) + " has " + countInversions(values) + " inversions");
    }
}
