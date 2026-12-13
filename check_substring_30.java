class Concept30 {
    static boolean containsSubstring(String text, String substring) {
        if (text == null || substring == null) return false;
        if (substring.isEmpty()) return true;
        for (int start = 0; start <= text.length() - substring.length(); start++) {
            int offset = 0;
            while (offset < substring.length() && text.charAt(start + offset) == substring.charAt(offset)) {
                offset++;
            }
            if (offset == substring.length()) return true;
        }
        return false;
    }

    public static void main(String[] args) {
        String text = "Java makes programming enjoyable";
        System.out.println("Contains 'program': " + containsSubstring(text, "program"));
        System.out.println("Contains 'Python': " + containsSubstring(text, "Python"));
    }
}
