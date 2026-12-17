import java.util.Arrays;

class Concept60 {
    static int findMissing(int[] values) {
        int n = values.length + 1;
        int expectedXor = 0, actualXor = 0;
        for (int i = 1; i <= n; i++) expectedXor ^= i;
        for (int value : values) actualXor ^= value;
        return expectedXor ^ actualXor;
    }

    public static void main(String[] args) {
        int[] values = {1, 2, 4, 5, 6};
        System.out.println("Array: " + Arrays.toString(values));
        System.out.println("Missing number: " + findMissing(values));
    }
}
