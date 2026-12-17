import java.util.LinkedHashMap;
import java.util.Map;

class Concept32 {
    static Map<Character, Integer> characterFrequency(String text) {
        Map<Character, Integer> frequencies = new LinkedHashMap<Character, Integer>();
        for (char c : text.toCharArray()) {
            frequencies.put(c, frequencies.containsKey(c) ? frequencies.get(c) + 1 : 1);
        }
        return frequencies;
    }

    public static void main(String[] args) {
        String text = "banana";
        System.out.println("Character frequencies in " + text + ":");
        for (Map.Entry<Character, Integer> entry : characterFrequency(text).entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}
