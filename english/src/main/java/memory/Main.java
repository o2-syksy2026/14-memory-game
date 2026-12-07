package memory;

import java.io.PrintStream;
import java.util.Scanner;

/**
 * Asks for moves, prints the board, and waits one second so the player can
 * memorise the turned symbols. The rules are in {@link Board}.
 *
 * <p>
 * The board is shuffled on every run. The program does not use a seed.
 */
public class Main {

    /**
     * How long the turned cards stay visible before the turn is resolved.
     * The real game always sleeps for this long.
     */
    public static final long PAUSE_MILLIS = 1000;

    /**
     * Starts a 4×4 memory game. The pause is {@link #sleep}, so the program
     * calls {@link Thread#sleep(long)} with {@link #PAUSE_MILLIS}.
     *
     * @param arguments not used
     * @throws InterruptedException if the one-second wait is interrupted
     */
    public static void main(String[] arguments) throws InterruptedException {
        // TODO: Start a game on new Board(4, 4). Read moves with a Scanner on
        // System.in, print to System.out, and pass Main::sleep as the pause.
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * The real game's pause. Calls {@link Thread#sleep(long)}.
     *
     * @param milliseconds how long to wait; in the game this is {@link #PAUSE_MILLIS}
     * @throws InterruptedException if the sleep is interrupted
     */
    public static void sleep(long milliseconds) throws InterruptedException {
        // TODO: Call Thread.sleep for the given number of milliseconds.
        // In the game that number is PAUSE_MILLIS (1000). Do not call this from Board.
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Plays one game. Returns when every pair has been found or the input ends.
     *
     * <p>
     * When both cards of the turn are face up, the grid is printed with the
     * symbols visible. Then {@code pause.pause(PAUSE_MILLIS)} is called.
     * A pair stays face up. After a miss the cards turn face down and the
     * grid is printed again as it was before the turn.
     *
     * @param scanner lines the moves are read from
     * @param out where the game is printed
     * @param board the board to play
     * @param pause the wait before the turn is resolved; the real game passes {@link #sleep}
     * @throws InterruptedException if the pause is interrupted
     */
    static void play(Scanner scanner, PrintStream out, Board board, Pause pause)
            throws InterruptedException {
        // TODO: Print these lines and then a blank line:
        // "Memory game"
        // "The board has pairs of the same letter. Turn two cards each turn."
        // "The turned letters stay visible for one second. A pair stays open, a miss turns back."
        // "Enter a row and a column separated by a space, for example 0 1."
        // Repeat until board.isGameOver():
        // print board.render() and a blank line, ask for the first card with
        // the prompt "First card (row column): ", print the board again,
        // and ask for the second card with "Second card (row column): ".
        // If asking returns false, the input ended: return immediately.
        // Print the board with both cards visible, flush, and call
        // pause.pause(PAUSE_MILLIS). Read isMatch() before completeTurn(),
        // because finishing the turn clears the open count. Then print the board.
        // For a pair print "Pair found!". For a miss print
        // "No pair, the cards turn back."
        // Print "Turns: N" and a blank line.
        // When the game is over, print the board and
        // "All pairs were found in N turns."
        // Indexes start at zero. The top-left cell is "0 0".
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Asks for one valid card. An invalid line is asked again.
     *
     * @param scanner lines the move is read from
     * @param out where messages are printed
     * @param board the board to play
     * @param prompt the question shown to the player
     * @return {@code false} if the input ended
     */
    private static boolean turnNext(Scanner scanner, PrintStream out, Board board, String prompt) {
        // TODO: Print the prompt without a newline and read one whole line.
        // If the input ended, print a blank line and "Input ended." and return false.
        // Trim the line. An empty line, or a line that does not split into two
        // parts on whitespace, prints "Enter a row and a column, for example 0 1."
        // and asks again. Parse the two parts as whole numbers and pass them
        // unchanged to board.turnUp: they are 0-based indexes, not a two-digit code.
        // If they are not whole numbers, print
        // "Enter the row and the column as whole numbers."
        // If turnUp throws IllegalArgumentException or IllegalStateException,
        // print the exception message, or "The move is not allowed." when the
        // message is null or blank. An invalid line does not use up a turn.
        // When the card turns up, return true.
        throw new UnsupportedOperationException("TODO");
    }
}
