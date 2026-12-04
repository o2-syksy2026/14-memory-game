package memory;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

/**
 * Checks the main program's turn: the reveal grid is printed before the pause,
 * the pause is 1000 ms but the test does not sleep, and after a miss the grid
 * is printed again as it was before the turn.
 */
@Timeout(10)
public class MainTest {

    private static final String HIDDEN_2X2 = ""
            + "  0 1\n"
            + "0 # #\n"
            + "1 # #\n";

    private static final String MISS_REVEAL = ""
            + "  0 1\n"
            + "0 B A\n"
            + "1 # #\n";

    private static final String PAIR_REVEAL = ""
            + "  0 1\n"
            + "0 # A\n"
            + "1 A #\n";

    @Test
    void pauseIsOneSecondAndTheTestDoesNotSleep() {
        assertEquals(1000L, Main.PAUSE_MILLIS);
        List<Long> waits = new ArrayList<>();
        play("0 0\n0 1\n", TestBoards.small(), waits);
        assertEquals(List.of(Main.PAUSE_MILLIS), waits);
    }

    @Test
    void missPrintsTheRevealThenTheOriginalGridAfterThePause() throws Exception {
        List<String> beforePause = new ArrayList<>();
        String all = play("0 0\n0 1\n", TestBoards.small(), new ArrayList<>(), beforePause);

        assertEquals(1, beforePause.size());
        assertTrue(beforePause.get(0).endsWith(MISS_REVEAL), beforePause.get(0));
        assertFalse(beforePause.get(0).contains("No pair"));

        String after = all.substring(beforePause.get(0).length());
        assertTrue(after.contains(HIDDEN_2X2), after);
        assertTrue(after.contains("No pair, the cards turn back."), after);
        int revealAt = all.indexOf(MISS_REVEAL);
        assertTrue(revealAt >= 0);
        assertTrue(all.indexOf(HIDDEN_2X2, revealAt + MISS_REVEAL.length()) > revealAt);
    }

    @Test
    void pairStaysInTheOutputAfterThePause() throws Exception {
        List<String> beforePause = new ArrayList<>();
        String all = play("0 1\n1 0\n", TestBoards.small(), new ArrayList<>(), beforePause);

        assertEquals(1, beforePause.size());
        assertTrue(beforePause.get(0).endsWith(PAIR_REVEAL), beforePause.get(0));
        String after = all.substring(beforePause.get(0).length());
        assertTrue(after.contains(PAIR_REVEAL), after);
        assertTrue(after.contains("Pair found!"), after);
        assertFalse(after.contains(HIDDEN_2X2), after);
    }

    @Test
    void missRestoresTheGridFromBeforeTheTurnAfterThePause() throws Exception {
        String pairGrid = ""
                + "  0 1 2 3\n"
                + "0 # # A #\n"
                + "1 # A # #\n"
                + "2 # # # #\n"
                + "3 # # # #\n";
        String missReveal = ""
                + "  0 1 2 3\n"
                + "0 B G A #\n"
                + "1 # A # #\n"
                + "2 # # # #\n"
                + "3 # # # #\n";
        List<String> beforePause = new ArrayList<>();
        String all = play(
                "0 2\n1 1\n0 0\n0 1\n",
                TestBoards.example(),
                new ArrayList<>(),
                beforePause);

        assertEquals(2, beforePause.size());
        assertEquals(1000L, Main.PAUSE_MILLIS);
        assertTrue(beforePause.get(1).endsWith(missReveal), beforePause.get(1));
        String after = all.substring(beforePause.get(1).length());
        assertTrue(after.startsWith(pairGrid), after);
        assertTrue(after.contains("No pair, the cards turn back."));
    }

    private static String play(String input, Board board, List<Long> waits) {
        try {
            return play(input, board, waits, new ArrayList<>());
        } catch (Exception exception) {
            throw new AssertionError(exception);
        }
    }

    private static String play(String input, Board board, List<Long> waits, List<String> beforePause)
            throws Exception {
        ByteArrayOutputStream memory = new ByteArrayOutputStream();
        PrintStream out = new PrintStream(memory, true, StandardCharsets.UTF_8);
        Pause pause = milliseconds -> {
            waits.add(milliseconds);
            beforePause.add(memory.toString(StandardCharsets.UTF_8));
        };
        Main.play(new Scanner(input), out, board, pause);
        return memory.toString(StandardCharsets.UTF_8);
    }
}
