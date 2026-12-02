package org.texttest.tutorial.minesweeper;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.Optional;
import java.util.logging.Logger;

/**
 * Reads minefields one at a time. Each starts with a line giving its height and width, followed by
 * one line per row, where '*' is a mine. A line "0 0" ends the input.
 */
public class MinefieldReader {

    private static final Logger LOGGER = Logger.getLogger("Minefield");

    private final BufferedReader input;

    public MinefieldReader(BufferedReader input) {
        this.input = input;
    }

    /**
     * @return the next minefield, or empty when the input has ended.
     */
    public Optional<Minefield> readNext() throws IOException {
        String shape = input.readLine();
        if (shape == null || shape.strip().equals("0 0")) {
            return Optional.empty();
        }
        String[] dimensions = shape.strip().split("\\s+");
        int height = Integer.parseInt(dimensions[0]);
        int width = Integer.parseInt(dimensions[1]);
        LOGGER.info(() -> String.format("found minefield with shape (%d, %d)", height, width));

        Minefield field = new Minefield(height, width);
        for (int row = 0; row < height; row++) {
            String line = input.readLine();
            if (line == null) {
                return Optional.empty();
            }
            placeMines(field, row, line);
        }
        return Optional.of(field);
    }

    private static void placeMines(Minefield field, int row, String line) {
        int columns = Math.min(line.length(), field.getWidth());
        for (int column = 0; column < columns; column++) {
            if (line.charAt(column) == '*') {
                int mineColumn = column;
                LOGGER.info(() -> String.format("found mine at (%d, %d)", row, mineColumn));
                field.placeMine(row, column);
            }
        }
    }
}
