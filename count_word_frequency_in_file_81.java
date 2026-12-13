import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;

class Concept81 {
    static Map<String, Integer> wordFrequency(Path file) throws IOException {
        Map<String, Integer> frequencies = new TreeMap<String, Integer>();
        String content = new String(Files.readAllBytes(file), StandardCharsets.UTF_8).toLowerCase();
        for (String word : content.split("[^\\p{L}\\p{N}]+")) {
            if (!word.isEmpty()) frequencies.put(word, frequencies.containsKey(word) ? frequencies.get(word) + 1 : 1);
        }
        return frequencies;
    }

    public static void main(String[] args) throws IOException {
        Path temporary = null;
        try {
            Path file;
            if (args.length > 0) {
                file = Paths.get(args[0]);
            } else {
                temporary = Files.createTempFile("java100-words-", ".txt");
                Files.write(temporary, Collections.singletonList("Java is simple, and Java is powerful."), StandardCharsets.UTF_8);
                file = temporary;
            }
            for (Map.Entry<String, Integer> entry : wordFrequency(file).entrySet()) {
                System.out.println(entry.getKey() + " -> " + entry.getValue());
            }
        } finally {
            if (temporary != null) Files.deleteIfExists(temporary);
        }
    }
}
