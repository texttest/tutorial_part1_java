package org.texttest.tutorial.logdump;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/**
 * Gathers the error logs of all the applications into one archive, 'logs.zip', in the current folder.
 * The logs are in the folder 'logs' in your home directory, unless the environment variable
 * LOG_LOCATION gives another folder.
 */
public class LogDump {

    private static final List<String> APPLICATIONS = List.of("app1", "app2", "app3");
    private static final Path DUMP = Path.of("logs.zip");

    public static void main(String[] args) throws IOException {
        System.err.println("about to gather logs");
        Path logLocation = findLogLocation();
        List<Path> pathsToCollect = APPLICATIONS.stream()
                .map(application -> logLocation.resolve(application).resolve("errors.log"))
                .toList();

        System.err.println("about to make zip file of all logs");
        try (ZipOutputStream dump = new ZipOutputStream(Files.newOutputStream(DUMP))) {
            for (Path path : pathsToCollect) {
                if (Files.exists(path)) {
                    String entryName = entryName(path);
                    System.err.println("adding file " + entryName);
                    dump.putNextEntry(new ZipEntry(entryName));
                    Files.copy(path, dump);
                    dump.closeEntry();
                }
            }
        }
    }

    private static Path findLogLocation() {
        String logLocation = System.getenv("LOG_LOCATION");
        if (logLocation != null) {
            return Path.of(logLocation);
        }
        return Path.of(System.getProperty("user.home"), "logs");
    }

    /**
     * The path inside the archive: the file's path with '/' between folders, and without any
     * drive letter or leading '/'.
     */
    private static String entryName(Path path) {
        return path.toString().replace('\\', '/').replaceFirst("^([A-Za-z]:)?/+", "");
    }
}
