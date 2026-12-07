package memory;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

/**
 * Checks that every pair was dealt onto the board and that the pairs are
 * visible once they have all been found. The test does not check positions.
 */
@Timeout(10)
public class PairsTest {

    @Test
    void allPairsAreDealtAndShownWhenFound() {
        checkBoard(new Board(2, 2));
        checkBoard(new Board(4, 4));
    }

    private static void checkBoard(Board board) {
        int cells = board.getRows() * board.getColumns();
        Map<String, Integer> counts = new HashMap<>();
        int counted = 0;
        for (int row = 0; row < board.getRows(); row++) {
            for (int column = 0; column < board.getColumns(); column++) {
                Card card = board.getCard(row, column);
                assertFalse(card.isFaceUp());
                counts.merge(card.getSymbol(), 1, Integer::sum);
                counted++;
            }
        }
        assertEquals(cells, counted);
        assertEquals(cells / 2, counts.size());
        for (int pairIndex = 0; pairIndex < cells / 2; pairIndex++) {
            String symbol = String.valueOf((char) ('A' + pairIndex));
            assertEquals(2, counts.get(symbol), symbol);
        }
        for (Integer count : counts.values()) {
            assertEquals(2, count);
        }

        for (String symbol : counts.keySet()) {
            int[][] positions = find(board, symbol);
            board.turnUp(positions[0][0], positions[0][1]);
            board.turnUp(positions[1][0], positions[1][1]);
            assertTrue(board.isMatch(), symbol);
            board.completeTurn();
        }

        assertTrue(board.isGameOver());
        String grid = board.render();
        assertFalse(grid.contains(String.valueOf(Board.FACE_DOWN)));
        for (String symbol : counts.keySet()) {
            assertEquals(2, countOccurrences(grid, symbol), symbol);
        }
    }

    private static int[][] find(Board board, String symbol) {
        int[][] found = new int[2][2];
        int hits = 0;
        for (int row = 0; row < board.getRows(); row++) {
            for (int column = 0; column < board.getColumns(); column++) {
                if (symbol.equals(board.getCard(row, column).getSymbol())) {
                    found[hits][0] = row;
                    found[hits][1] = column;
                    hits++;
                }
            }
        }
        assertEquals(2, hits, symbol);
        return found;
    }

    private static int countOccurrences(String text, String symbol) {
        int count = 0;
        int start = 0;
        while ((start = text.indexOf(symbol, start)) >= 0) {
            count++;
            start += symbol.length();
        }
        return count;
    }
}
