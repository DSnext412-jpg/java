import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

class Concept65 {
    static List<Integer> longestIncreasingSubsequence(int[] values) {
        if (values.length == 0) return Collections.emptyList();
        int[] lengths = new int[values.length];
        int[] previous = new int[values.length];
        Arrays.fill(lengths, 1);
        Arrays.fill(previous, -1);
        int bestIndex = 0;
        for (int i = 1; i < values.length; i++) {
            for (int j = 0; j < i; j++) {
                if (values[j] < values[i] && lengths[j] + 1 > lengths[i]) {
                    lengths[i] = lengths[j] + 1;
                    previous[i] = j;
                }
            }
            if (lengths[i] > lengths[bestIndex]) bestIndex = i;
        }
        List<Integer> result = new ArrayList<Integer>();
        for (int i = bestIndex; i >= 0; i = previous[i]) result.add(values[i]);
        Collections.reverse(result);
        return result;
    }

    public static void main(String[] args) {
        int[] values = {10, 9, 2, 5, 3, 7, 101, 18};
        System.out.println("LIS: " + longestIncreasingSubsequence(values));
    }
}
