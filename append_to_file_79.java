import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.Collections;

class Concept79 {
    static void appendLine(Path file, String line) throws IOException {
        Files.write(file, Collections.singletonList(line), StandardCharsets.UTF_8,
                StandardOpenOption.CREATE, StandardOpenOption.APPEND);
    }

    public static void main(String[] args) throws IOException {
        Path temporary = null;
        try {
            Path file;
            String text;
            if (args.length > 0) {
                file = Paths.get(args[0]);
                text = args.length > 1 ? args[1] : "Appended line";
            } else {
                temporary = Files.createTempFile("java100-append-", ".txt");
                Files.write(temporary, Collections.singletonList("Original line"), StandardCharsets.UTF_8);
                file = temporary;
                text = "Appended line";
            }
            appendLine(file, text);
            System.out.println("File content after append:");
            for (String line : Files.readAllLines(file, StandardCharsets.UTF_8)) System.out.println(line);
        } finally {
            if (temporary != null) Files.deleteIfExists(temporary);
        }
    }
}
