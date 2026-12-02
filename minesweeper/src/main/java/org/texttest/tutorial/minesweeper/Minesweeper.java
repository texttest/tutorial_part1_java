package org.texttest.tutorial.minesweeper;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.util.Arrays;
import java.util.Optional;
import java.util.logging.FileHandler;
import java.util.logging.Formatter;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

/**
 * Reads minefields from standard input and writes the clues for each one to standard output.
 */
public class Minesweeper {

    private static final Logger LOGGER = Logger.getLogger("Minefield");

    private static final String HELP_TEXT = """
            Input minefields to standard input, this program will write the corresponding 'clues' to standard output.

            Several minefields may be input in this format:

            4 4
            *...
            ....
            .*..
            ....
            3 5
            **...
            .....
            .*...
            0 0
            """;

    public static void main(String[] args) throws IOException {
        if (Arrays.asList(args).contains("--help")) {
            HELP_TEXT.lines().forEach(System.out::println);
            System.out.println();
            return;
        }
        FileHandler logFile = configureLogging();
        try {
            BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
            writeClues(new MinefieldReader(input), System.out);
        } finally {
            logFile.close();
        }
    }

    static void writeClues(MinefieldReader reader, PrintStream output) throws IOException {
        int fieldNumber = 0;
        Optional<Minefield> field;
        while ((field = reader.readNext()).isPresent()) {
            fieldNumber++;
            if (fieldNumber > 1) {
                output.println();
            }
            output.println("Field #" + fieldNumber + ":");
            field.get().getClues().forEach(output::println);
        }
    }

    /**
     * Appends to 'minesweeper.log' in the current folder. Each line is the milliseconds part of the
     * time, then the message.
     */
    private static FileHandler configureLogging() throws IOException {
        FileHandler fileHandler = new FileHandler("minesweeper.log", true);
        fileHandler.setFormatter(new Formatter() {
            @Override
            public String format(LogRecord logRecord) {
                return (logRecord.getMillis() % 1000) + " " + formatMessage(logRecord) + System.lineSeparator();
            }
        });
        LOGGER.setUseParentHandlers(false);
        LOGGER.addHandler(fileHandler);
        return fileHandler;
    }
}
