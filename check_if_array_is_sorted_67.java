class Concept67 {
    static boolean isSortedAscending(int[] values) {
        for (int i = 1; i < values.length; i++) {
            if (values[i] < values[i - 1]) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println("[1, 2, 2, 5] sorted: " + isSortedAscending(new int[]{1, 2, 2, 5}));
        System.out.println("[1, 4, 3] sorted: " + isSortedAscending(new int[]{1, 4, 3}));
    }
}
