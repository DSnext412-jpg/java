import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;

class Concept78 {
    static void copy(Path source, Path destination) throws IOException {
        if (!Files.isRegularFile(source)) throw new IOException("Source is not a regular file: " + source);
        Files.copy(source, destination);
    }

    public static void main(String[] args) throws IOException {
        Path temporaryDirectory = null;
        try {
            Path source, destination;
            if (args.length >= 2) {
                source = Paths.get(args[0]);
                destination = Paths.get(args[1]);
            } else {
                temporaryDirectory = Files.createTempDirectory("java100-copy-");
                source = temporaryDirectory.resolve("source.txt");
                destination = temporaryDirectory.resolve("destination.txt");
                Files.write(source, Arrays.asList("Copy this content", "to another file"), StandardCharsets.UTF_8);
            }
            copy(source, destination);
            System.out.println("Copied " + source + " to " + destination);
            System.out.println("Destination size: " + Files.size(destination) + " bytes");
        } finally {
            if (temporaryDirectory != null) {
                Files.deleteIfExists(temporaryDirectory.resolve("source.txt"));
                Files.deleteIfExists(temporaryDirectory.resolve("destination.txt"));
                Files.deleteIfExists(temporaryDirectory);
            }
        }
    }
}
