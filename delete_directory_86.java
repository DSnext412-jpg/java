import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;

class Concept86 {
    static void deleteRecursively(Path directory) throws IOException {
        if (!Files.exists(directory)) return;
        if (!Files.isDirectory(directory)) throw new IOException("Not a directory: " + directory);
        Files.walkFileTree(directory, new SimpleFileVisitor<Path>() {
            @Override
            public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) throws IOException {
                Files.delete(file);
                return FileVisitResult.CONTINUE;
            }

            @Override
            public FileVisitResult postVisitDirectory(Path dir, IOException error) throws IOException {
                if (error != null) throw error;
                Files.delete(dir);
                return FileVisitResult.CONTINUE;
            }
        });
    }

    public static void main(String[] args) throws IOException {
        Path temporary = null;
        try {
            Path directory;
            if (args.length > 0) {
                directory = Paths.get(args[0]);
            } else {
                temporary = Files.createTempDirectory("java100-remove-");
                Path nested = Files.createDirectory(temporary.resolve("nested"));
                Files.write(nested.resolve("sample.txt"), new byte[]{1, 2, 3});
                directory = temporary;
            }
            deleteRecursively(directory);
            System.out.println("Directory deleted: " + !Files.exists(directory));
        } finally {
            if (temporary != null) deleteRecursively(temporary);
        }
    }
}
