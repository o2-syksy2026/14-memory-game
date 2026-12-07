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
        play(new Scanner(System.in), System.out, new Board(4, 4), Main::sleep);
    }

    /**
     * The real game's pause. Calls {@link Thread#sleep(long)}.
     *
     * @param milliseconds how long to wait; in the game this is {@link #PAUSE_MILLIS}
     * @throws InterruptedException if the sleep is interrupted
     */
    public static void sleep(long milliseconds) throws InterruptedException {
        Thread.sleep(milliseconds);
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
        out.println("Memory game");
        out.println("The board has pairs of the same letter. Turn two cards each turn.");
        out.println("The turned letters stay visible for one second. A pair stays open, a miss turns back.");
        out.println("Enter a row and a column separated by a space, for example 0 1.");
        out.println();
        while (!board.isGameOver()) {
            out.print(board.render());
            out.println();
            if (!turnNext(scanner, out, board, "First card (row column): ")) {
                return;
            }
            out.print(board.render());
            out.println();
            if (!turnNext(scanner, out, board, "Second card (row column): ")) {
                return;
            }
            out.print(board.render());
            out.flush();
            pause.pause(PAUSE_MILLIS);
            boolean pair = board.isMatch();
            board.completeTurn();
            out.print(board.render());
            if (pair) {
                out.println("Pair found!");
            } else {
                out.println("No pair, the cards turn back.");
            }
            out.println("Turns: " + board.getTurnCount());
            out.println();
        }
        out.print(board.render());
        out.println("All pairs were found in " + board.getTurnCount() + " turns.");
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
        while (true) {
            out.print(prompt);
            if (!scanner.hasNextLine()) {
                out.println();
                out.println("Input ended.");
                return false;
            }
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                out.println("Enter a row and a column, for example 0 1.");
                continue;
            }
            String[] parts = line.split("\\s+");
            if (parts.length != 2) {
                out.println("Enter a row and a column, for example 0 1.");
                continue;
            }
            try {
                int row = Integer.parseInt(parts[0]);
                int column = Integer.parseInt(parts[1]);
                board.turnUp(row, column);
                return true;
            } catch (NumberFormatException exception) {
                out.println("Enter the row and the column as whole numbers.");
            } catch (IllegalArgumentException | IllegalStateException exception) {
                String message = exception.getMessage();
                out.println(message == null || message.isBlank() ? "The move is not allowed." : message);
            }
        }
    }
}
