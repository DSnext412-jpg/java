class Concept17 {
    static boolean areAnagrams(String first, String second) {
        if (first == null || second == null) return false;
        String a = first.replaceAll("\\s+", "").toLowerCase();
        String b = second.replaceAll("\\s+", "").toLowerCase();
        if (a.length() != b.length()) return false;
        int[] frequencies = new int[65536];
        for (int i = 0; i < a.length(); i++) {
            frequencies[a.charAt(i)]++;
            frequencies[b.charAt(i)]--;
        }
        for (int frequency : frequencies) {
            if (frequency != 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println("listen / silent: " + areAnagrams("listen", "silent"));
        System.out.println("Dormitory / dirty room: " + areAnagrams("Dormitory", "dirty room"));
        System.out.println("hello / world: " + areAnagrams("hello", "world"));
    }
}
