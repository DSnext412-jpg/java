import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

class Concept83 {
    static String fileStatus(Path path) {
        if (Files.isRegularFile(path)) return "Regular file exists";
        if (Files.isDirectory(path)) return "Path exists and is a directory";
        if (Files.exists(path)) return "Path exists but is not a regular file";
        return "Path does not exist";
    }

    public static void main(String[] args) throws IOException {
        if (args.length > 0) {
            System.out.println(fileStatus(Paths.get(args[0])));
            return;
        }
        Path temporary = Files.createTempFile("java100-exists-", ".txt");
        try {
            System.out.println(fileStatus(temporary));
        } finally {
            Files.deleteIfExists(temporary);
        }
        System.out.println("After cleanup: " + fileStatus(temporary));
    }
}
