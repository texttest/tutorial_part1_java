package org.texttest.tutorial.logdump;

import java.io.IOException;
import java.util.zip.ZipFile;

/**
 * Prints the name and size of each file in a zip archive, such as the one LogDump makes.
 */
public class ReadDump {

    public static void main(String[] args) throws IOException {
        if (args.length < 1) {
            System.err.println("usage: ReadDump <zip file>");
            System.exit(1);
        }
        String dumpName = args[0];
        System.out.println("found dump: " + dumpName);
        try (ZipFile dump = new ZipFile(dumpName)) {
            System.out.println("name size");
            dump.stream().forEach(entry -> System.out.println(entry.getName() + " " + entry.getSize()));
        }
    }
}
