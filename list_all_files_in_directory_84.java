import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

class Concept84 {
    static List<Path> listFiles(Path directory) throws IOException {
        if (!Files.isDirectory(directory)) throw new IOException("Not a directory: " + directory);
        try (Stream<Path> paths = Files.list(directory)) {
            return paths.filter(Files::isRegularFile).sorted().collect(Collectors.toList());
        }
    }

    public static void main(String[] args) throws IOException {
        Path temporary = null;
        try {
            Path directory;
            if (args.length > 0) {
                directory = Paths.get(args[0]);
            } else {
                temporary = Files.createTempDirectory("java100-list-");
                Files.write(temporary.resolve("b.txt"), Collections.singletonList("b"), StandardCharsets.UTF_8);
                Files.write(temporary.resolve("a.txt"), Collections.singletonList("a"), StandardCharsets.UTF_8);
                directory = temporary;
            }
            for (Path file : listFiles(directory)) System.out.println(file.getFileName());
        } finally {
            if (temporary != null) {
                Files.deleteIfExists(temporary.resolve("a.txt"));
                Files.deleteIfExists(temporary.resolve("b.txt"));
                Files.deleteIfExists(temporary);
            }
        }
    }
}
