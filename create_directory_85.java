import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

class Concept85 {
    static Path createDirectory(Path directory) throws IOException {
        return Files.createDirectories(directory);
    }

    public static void main(String[] args) throws IOException {
        Path temporaryRoot = null;
        try {
            Path directory;
            if (args.length > 0) {
                directory = Paths.get(args[0]);
            } else {
                temporaryRoot = Files.createTempDirectory("java100-create-");
                directory = temporaryRoot.resolve("parent").resolve("child");
            }
            createDirectory(directory);
            System.out.println("Directory created: " + directory);
            System.out.println("Is directory: " + Files.isDirectory(directory));
        } finally {
            if (temporaryRoot != null) {
                Files.deleteIfExists(temporaryRoot.resolve("parent").resolve("child"));
                Files.deleteIfExists(temporaryRoot.resolve("parent"));
                Files.deleteIfExists(temporaryRoot);
            }
        }
    }
}
