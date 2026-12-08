package sudoku;

import grid.Grid;

/**
 * This exercise has been heavily inspired by the programming exercises in the
 * MOOC course held by the University of Helsinki:
 *
 * https://ohjelmointi-24.mooc.fi/osa-5/1-lisaa-listoja
 * https://programming-24.mooc.fi/part-5/1-more-lists
 *
 * In the original exercise, the focus is in validating the different rows,
 * columns and subgrids of a Sudoku board represented as nested lists. This
 * exercise takes a bit different approach by separating the logic of the Sudoku
 * game into this class and using the Grid class to store the numbers in a
 * two-dimensional grid.
 */
public class Sudoku {

    private static final int SIZE = 9;
    private static final int SUBGRID_SIZE = 3;
    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 9;

    // The Sudoku uses the Grid class to store the numbers on the board:
    private final Grid<Integer> board;

    /**
     * Creates a new Sudoku board with the given numbers. The board is a 9x9 grid
     * where each cell can contain a number from 1 to 9. The given board can be
     * partially filled, but it must be a valid Sudoku board.
     *
     * @param board a partially filled Sudoku board
     */
    public Sudoku(Grid<Integer> board) {
        this.board = board;
    }

    /**
     * This method places the given number in the given row and column. The row and
     * column indices are zero-based, so they should be in the range of 0-8. The
     * number should be between 1 and 9. If the number is already in the same row,
     * column or 3x3 subgrid, the method should throws an IllegalArgumentException.
     *
     * @param row    the row index (0-8)
     * @param col    the column index (0-8)
     * @param number the number to place in the cell (1-9)
     * @throws IllegalArgumentException if the number cannot be placed
     */
    public void setNumber(int row, int col, int number) throws IllegalArgumentException {
        /*
         * Before placing the number, you should check that the number is not already
         * in the same row, column or 3x3 subgrid. You should also check that the given
         * row and column are within the bounds of the board and that the number is
         * between 1 and 9. If any of these conditions are not met, you should throw an
         * IllegalArgumentException.
         *
         * You will likely want to create separate private methods for checking the row,
         * column and subgrid!
         */

        checkRowAndColumn(row, col);
        checkNumber(number);

        if (isNumberInRow(row, col, number)
                || isNumberInColumn(row, col, number)
                || isNumberInSubgrid(row, col, number)) {
            throw new IllegalArgumentException("Number " + number
                    + " already exists in the same row, column or subgrid");
        }

        board.set(row, col, number);
    }

    /**
     * This method returns the number in the given row and column. If the cell is
     * empty, the method returns null.
     *
     * @param row the row index (0-8)
     * @param col the column index (0-8)
     * @return the number in the cell or null if the cell is empty
     */
    public Integer getNumber(int row, int col) throws IllegalArgumentException {
        // TODO: use the board object to get the number in the given row and column

        checkRowAndColumn(row, col);
        return board.get(row, col);
    }

    /**
     * This method checks if the Sudoku board is solved. The board is solved if all
     * cells are filled and the numbers are valid.
     *
     * @return true if the board is solved, false otherwise
     */
    public boolean isSolved() {
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                Integer number = board.get(row, col);
                if (number == null || number < MIN_NUMBER || number > MAX_NUMBER) {
                    return false;
                }
                if (isNumberInRow(row, col, number)
                        || isNumberInColumn(row, col, number)
                        || isNumberInSubgrid(row, col, number)) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * This method returns a string representation of the Sudoku board. The board
     * should be formatted as a 9x9 grid with the numbers separated by spaces. Empty
     * cells should be represented with a dot. Pipes and dashes should be used to
     * separate the 3x3 subgrids. For example:
     *
     * 2 6 7 | 8 3 9 | 5 . 4
     * 9 8 3 | 5 1 . | 6 . 2
     * 4 5 1 | 6 . . | 8 3 9
     * ------ ------- ------
     * 5 1 9 | . 4 6 | 3 2 8
     * 8 . 2 | 1 . 5 | 7 . 6
     * 6 7 4 | 3 2 . | . . 5
     * ------ ------- ------
     * . . . | 4 5 7 | 2 6 3
     * 3 2 . | . 8 . | . 5 7
     * 7 4 5 | . . 3 | 9 . 1
     *
     * The game above has been borrowed from the mooc course held by the University
     * of Helsinki. https://ohjelmointi-24.mooc.fi/osa-5/1-lisaa-listoja
     */
    @Override
    public String toString() {
        // TODO: Build the string representation of the Sudoku in the correct format
        StringBuilder text = new StringBuilder();

        for (int row = 0; row < SIZE; row++) {
            if (row > 0 && row % SUBGRID_SIZE == 0) {
                text.append("------ ------- ------\n");
            }

            for (int col = 0; col < SIZE; col++) {
                if (col > 0 && col % SUBGRID_SIZE == 0) {
                    text.append(" | ");
                } else if (col > 0) {
                    text.append(" ");
                }

                Integer number = board.get(row, col);
                text.append(number == null ? "." : number.toString());
            }

            text.append("\n");
        }

        return text.toString();
    }

    private void checkRowAndColumn(int row, int col) {
        if (!isValidIndex(row) || !isValidIndex(col)) {
            throw new IllegalArgumentException("Row and column must be between 0 and " + (SIZE - 1));
        }
    }

    private void checkNumber(int number) {
        if (number < MIN_NUMBER || number > MAX_NUMBER) {
            throw new IllegalArgumentException("Number must be between " + MIN_NUMBER
                    + " and " + MAX_NUMBER);
        }
    }

    private boolean isValidIndex(int index) {
        return index >= 0 && index < SIZE;
    }

    private boolean isNumberInRow(int row, int col, int number) {
        for (int c = 0; c < SIZE; c++) {
            if (c != col && containsNumber(row, c, number)) {
                return true;
            }
        }
        return false;
    }

    private boolean isNumberInColumn(int row, int col, int number) {
        for (int r = 0; r < SIZE; r++) {
            if (r != row && containsNumber(r, col, number)) {
                return true;
            }
        }
        return false;
    }

    private boolean isNumberInSubgrid(int row, int col, int number) {
        int firstRow = row - row % SUBGRID_SIZE;
        int firstCol = col - col % SUBGRID_SIZE;

        for (int r = firstRow; r < firstRow + SUBGRID_SIZE; r++) {
            for (int c = firstCol; c < firstCol + SUBGRID_SIZE; c++) {
                if ((r != row || c != col) && containsNumber(r, c, number)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean containsNumber(int row, int col, int number) {
        Integer value = board.get(row, col);
        return value != null && value == number;
    }
}
