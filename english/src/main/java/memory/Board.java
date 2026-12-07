package memory;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * The memory-game board and its rules.
 *
 * <p>
 * The public constructor places each pair in a random free cell with
 * {@link Random}. The other constructor lays out a given list of symbols row
 * by row. Tests use that constructor. The one-second wait is not in this
 * class: {@link Main} does it.
 */
public class Board {

    /**
     * The character drawn for a face-down card.
     */
    public static final char FACE_DOWN = '#';

    // TODO: Add the fields. None of them is static.
    // - private final int rows: the number of rows, set in the constructor.
    // - private final int columns: the number of columns, set in the constructor.
    // - private final Card[][] cards: the cards on the grid. The row is the first index.
    // - private int openCount: how many cards have been turned in this turn, 0, 1, or 2.
    //   Starts at 0.
    // - private int firstRow and private int firstColumn: the position of the first
    //   turned card, as zero-based array indexes.
    // - private int secondRow and private int secondColumn: the position of the second turned card.
    // - private int turnCount: how many turns have been finished. Starts at 0.

    /**
     * Creates a board and picks a free cell for every card.
     *
     * <p>
     * There are {@code rows * columns} cells. The count must be even.
     * Rows and columns are from 1 to 9. There are at most 26 pairs, so the
     * symbols are A–Z. Every run places the cards again, because this uses
     * {@code new Random()} with no seed.
     *
     * @param rows number of rows, 1–9
     * @param columns number of columns, 1–9
     * @throws IllegalArgumentException if the size is not allowed
     */
    public Board(int rows, int columns) {
        // TODO: Call checkSize first. Store rows and columns and create the
        // cards array. The pair count is rows * columns / 2. Pair 0 is "A",
        // pair 1 is "B", and so on: (char) ('A' + pairIndex).
        // Add each symbol to the deck twice. Collect every cell as
        // int[] { row, column }. With new Random() and no seed, pick a free
        // cell and remove it from the list so two cards cannot share a cell.
        // Place new Card(symbol) there. Every card starts face down.
        // Two dealt boards must not always be in the same order.
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Creates a board from the given symbols, row by row from left to right.
     * Tests use this so the cells stay the same. Do not change this.
     *
     * @param rows number of rows, 1–9
     * @param columns number of columns, 1–9
     * @param symbols the cell symbols, length {@code rows * columns}
     * @throws IllegalArgumentException if the size or the array is not allowed
     */
    Board(int rows, int columns, String[] symbols) {
        // TODO: Call checkSize. If symbols is null or its length is not
        // rows * columns, throw IllegalArgumentException with the message
        // "There must be as many symbols as cells."
        // Store the size, create the cards array, and place the symbols row by
        // row from left to right, each as new Card.
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Returns the number of rows.
     *
     * @return the number of rows
     */
    public int getRows() {
        // TODO: Return the rows field.
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Returns the number of columns.
     *
     * @return the number of columns
     */
    public int getColumns() {
        // TODO: Return the columns field.
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Returns how many turns have been played. The result is 0 at the start.
     *
     * @return the turn count
     */
    public int getTurnCount() {
        // TODO: Return the turnCount field. A new board returns 0.
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Returns the card on the board.
     *
     * @param row the row, starting at zero
     * @param column the column, starting at zero
     * @return the card in that cell
     * @throws IllegalArgumentException if the position is outside the board
     */
    public Card getCard(int row, int column) {
        // TODO: Call checkBounds and return cards[row][column].
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Turns one face-down card face up.
     *
     * <p>
     * Check in this order: the position is on the board, the card is not
     * already face up, and fewer than two cards are open. This method does
     * not wait and does not print.
     *
     * @param row the row, starting at zero
     * @param column the column, starting at zero
     * @throws IllegalArgumentException if the position is outside or the card is already face up
     * @throws IllegalStateException if two cards are already waiting for the turn to finish
     */
    public void turnUp(int row, int column) {
        // TODO: Do these in order. Do not wait and do not print.
        // 1. Call checkBounds. A position outside the board throws
        //    IllegalArgumentException and does not change the board.
        // 2. Get the card. If it is already face up, throw IllegalArgumentException
        //    with the message "The card is already face up." A found pair cannot
        //    be turned again. A card turned back after a miss can.
        // 3. If openCount is already 2, throw IllegalStateException with the message
        //    "Finish the turn before turning another card."
        // 4. Turn the card face up.
        // 5. If openCount is 0, store the position in the first card's fields.
        //    Otherwise store it in the second card's fields.
        // 6. Increase openCount by one.
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Tells whether the two cards of the turn have the same symbol.
     *
     * @return {@code true} only when exactly two cards are open and the symbols match
     */
    public boolean isMatch() {
        // TODO: If openCount is not 2, return false. Otherwise compare the two
        // open cards' getSymbol() results and return true only when they are equal.
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Finishes the turn. A pair stays face up. A miss turns both cards face down.
     * The turn count grows by one.
     *
     * @throws IllegalStateException if two cards are not open
     */
    public void completeTurn() {
        // TODO: If two cards are not open, throw IllegalStateException with the
        // message "Turn two cards before finishing the turn." The turn count
        // does not grow. If isMatch() is false, turn both cards face down.
        // A pair stays face up. Set openCount to 0 and increase turnCount by one.
        // One miss and then the found pairs use one more turn than there are pairs.
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Tells whether every pair has been found and no turn is in progress.
     *
     * @return {@code true} if every card is face up and {@code openCount} is 0
     */
    public boolean isGameOver() {
        // TODO: If openCount is not 0, return false even if every card is face up.
        // Otherwise visit every cell. If some card is not face up, return false.
        // If every card is face up, return true.
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Returns the board as text. Does not print anything.
     *
     * <p>
     * The first line is two spaces and the column numbers. Then one line per
     * row. A face-down cell is {@link #FACE_DOWN}. Every line ends with a newline.
     *
     * @return the board text
     */
    public String render() {
        // TODO: Return a string. Do not call System.out. Row and column numbers
        // start at zero. The first line is two spaces and the column numbers
        // separated by spaces. Each following line starts with the row number.
        // A space comes before each cell. A face-up cell is the card's symbol.
        // A face-down cell is FACE_DOWN (#). Every line, including the last,
        // ends with a newline. A face-down 2×2 board is "  0 1\n0 # #\n1 # #\n".
        throw new UnsupportedOperationException("TODO");
    }

    private static void checkSize(int rows, int columns) {
        // TODO: Throw IllegalArgumentException if rows or columns are not from 1
        // to 9 ("Rows and columns must be between 1 and 9."), if the cell count
        // is odd ("The number of cards must be even."), or if there would be
        // more than 26 pairs ("There can be at most 26 pairs.").
        throw new UnsupportedOperationException("TODO");
    }

    private void checkBounds(int row, int column) {
        // TODO: If the row or column is negative or at least the board size,
        // throw IllegalArgumentException with the message
        // "Row or column is outside the board."
        throw new UnsupportedOperationException("TODO");
    }
}
