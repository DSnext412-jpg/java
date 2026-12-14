import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

class Concept82 {
    static boolean deleteFile(Path file) throws IOException {
        if (Files.exists(file) && !Files.isRegularFile(file)) {
            throw new IOException("Not a regular file: " + file);
        }
        return Files.deleteIfExists(file);
    }

    public static void main(String[] args) throws IOException {
        Path temporary = null;
        try {
            Path file;
            if (args.length > 0) {
                file = Paths.get(args[0]);
            } else {
                temporary = Files.createTempFile("java100-delete-", ".txt");
                file = temporary;
            }
            System.out.println("File deleted: " + deleteFile(file));
            System.out.println("Still exists: " + Files.exists(file));
        } finally {
            if (temporary != null) Files.deleteIfExists(temporary);
        }
    }
}
