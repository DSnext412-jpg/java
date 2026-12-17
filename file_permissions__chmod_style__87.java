import java.io.File;
import java.io.IOException;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.PosixFilePermission;
import java.nio.file.attribute.PosixFilePermissions;
import java.util.EnumSet;
import java.util.Set;

class Concept87 {
    static String applyPermissions(Path path, String permissions) throws IOException {
        if (!permissions.matches("([r-][w-][x-]){3}")) {
            throw new IllegalArgumentException("Use nine-character chmod style, such as rwxr-x---");
        }
        if (!Files.exists(path)) throw new IOException("Path does not exist: " + path);
        if (FileSystems.getDefault().supportedFileAttributeViews().contains("posix")) {
            Set<PosixFilePermission> result = EnumSet.noneOf(PosixFilePermission.class);
            PosixFilePermission[] values = PosixFilePermission.values();
            for (int i = 0; i < 9; i++) {
                if (permissions.charAt(i) != '-') result.add(values[i]);
            }
            Files.setPosixFilePermissions(path, result);
            return PosixFilePermissions.toString(Files.getPosixFilePermissions(path));
        }
        File file = path.toFile();
        setFallbackPermissions(file, permissions, 0, "read");
        setFallbackPermissions(file, permissions, 1, "write");
        setFallbackPermissions(file, permissions, 2, "execute");
        return "readable=" + file.canRead() + ", writable=" + file.canWrite() + ", executable=" + file.canExecute();
    }

    private static void setFallbackPermissions(File file, String p, int type, String operation) {
        boolean owner = p.charAt(type) != '-';
        boolean group = p.charAt(type + 3) != '-';
        boolean others = p.charAt(type + 6) != '-';
        boolean enabled = owner || group || others;
        boolean ownerOnly = owner && !group && !others;
        if (operation.equals("read")) file.setReadable(enabled, ownerOnly);
        else if (operation.equals("write")) file.setWritable(enabled, ownerOnly);
        else file.setExecutable(enabled, ownerOnly);
    }

    public static void main(String[] args) throws IOException {
        Path temporary = null;
        try {
            Path file = args.length > 0 ? Paths.get(args[0]) : (temporary = Files.createTempFile("java100-chmod-", ".txt"));
            String mode = args.length > 1 ? args[1] : "rwxr-x---";
            System.out.println("Permissions: " + applyPermissions(file, mode));
        } finally {
            if (temporary != null) Files.deleteIfExists(temporary);
        }
    }
}
