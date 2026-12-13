import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;

class Concept77 {
    static long countLines(Path file) throws IOException {
        long count = 0;
        try (BufferedReader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
            while (reader.readLine() != null) count++;
        }
        return count;
    }

    public static void main(String[] args) throws IOException {
        Path temporary = null;
        try {
            Path file;
            if (args.length > 0) {
                file = Paths.get(args[0]);
            } else {
                temporary = Files.createTempFile("java100-lines-", ".txt");
                Files.write(temporary, Arrays.asList("First line", "Second line", "Third line"), StandardCharsets.UTF_8);
                file = temporary;
            }
            System.out.println("Line count: " + countLines(file));
        } finally {
            if (temporary != null) Files.deleteIfExists(temporary);
        }
    }
}
