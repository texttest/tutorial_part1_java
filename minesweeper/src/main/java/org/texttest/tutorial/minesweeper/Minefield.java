package org.texttest.tutorial.minesweeper;

import java.util.ArrayList;
import java.util.List;

/**
 * A rectangular minefield. Each square is either a mine, or the number of mines next to it: its clue.
 */
public class Minefield {

    private static final int MINE = -1;

    private final int height;
    private final int width;
    private final int[][] squares;

    public Minefield(int height, int width) {
        this.height = height;
        this.width = width;
        this.squares = new int[height][width];
    }

    public int getHeight() {
        return height;
    }

    public int getWidth() {
        return width;
    }

    public void placeMine(int row, int column) {
        squares[row][column] = MINE;
        for (int r = row - 1; r <= row + 1; r++) {
            for (int c = column - 1; c <= column + 1; c++) {
                if (isInside(r, c) && squares[r][c] != MINE) {
                    squares[r][c]++;
                }
            }
        }
    }

    /**
     * @return one line of text per row: '*' for a mine, otherwise the number of mines next to the square.
     */
    public List<String> getClues() {
        List<String> rows = new ArrayList<>(height);
        for (int[] row : squares) {
            StringBuilder line = new StringBuilder(width);
            for (int square : row) {
                line.append(square == MINE ? "*" : Integer.toString(square));
            }
            rows.add(line.toString());
        }
        return rows;
    }

    private boolean isInside(int row, int column) {
        return row >= 0 && row < height && column >= 0 && column < width;
    }
}
