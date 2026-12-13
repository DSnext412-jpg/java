import java.util.Arrays;

class Concept18 {
    static int[] copy(int[] source) {
        if (source == null) throw new IllegalArgumentException("source cannot be null");
        int[] destination = new int[source.length];
        for (int i = 0; i < source.length; i++) {
            destination[i] = source[i];
        }
        return destination;
    }

    public static void main(String[] args) {
        int[] source = {4, 8, 15, 16, 23, 42};
        int[] destination = copy(source);
        destination[0] = 99;
        System.out.println("Source:      " + Arrays.toString(source));
        System.out.println("Copied array: " + Arrays.toString(destination));
    }
}
