class Concept14 {
    static int countVowels(String text) {
        if (text == null) return 0;
        int count = 0;
        for (char c : text.toLowerCase().toCharArray()) {
            if ("aeiou".indexOf(c) >= 0) count++;
        }
        return count;
    }

    public static void main(String[] args) {
        String text = "Programming is enjoyable";
        System.out.println("Vowels in \"" + text + "\": " + countVowels(text));
    }
}
