package memory;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

/**
 * Grades part 1: the card and dealing the pairs. The class is accepted only
 * when every test passes.
 */
@Timeout(10)
public class BoardSetupTest {

    @Test
    void cardKeepsItsSymbolAndStartsFaceDown() {
        Card card = new Card("A");
        assertEquals("A", card.getSymbol());
        assertFalse(card.isFaceUp());
    }

    @Test
    void cardTurnsUpAndDown() {
        Card card = new Card("B");
        card.turnUp();
        assertTrue(card.isFaceUp());
        assertEquals("B", card.getSymbol());

        card.turnUp();
        assertTrue(card.isFaceUp());

        card.turnDown();
        assertFalse(card.isFaceUp());
        card.turnDown();
        assertFalse(card.isFaceUp());
    }

    @Test
    void cardRejectsAMissingSymbol() {
        assertThrows(IllegalArgumentException.class, () -> new Card(null));
        assertThrows(IllegalArgumentException.class, () -> new Card(""));
        assertThrows(IllegalArgumentException.class, () -> new Card("   "));
    }

    @Test
    void constructorRejectsBadDimensions() {
        assertThrows(IllegalArgumentException.class, () -> new Board(0, 4));
        assertThrows(IllegalArgumentException.class, () -> new Board(4, 0));
        assertThrows(IllegalArgumentException.class, () -> new Board(-1, 2));
        assertThrows(IllegalArgumentException.class, () -> new Board(2, -1));
        assertThrows(IllegalArgumentException.class, () -> new Board(10, 2));
        assertThrows(IllegalArgumentException.class, () -> new Board(2, 10));
        assertThrows(IllegalArgumentException.class, () -> new Board(3, 3));
        assertThrows(IllegalArgumentException.class, () -> new Board(1, 1));
        assertThrows(IllegalArgumentException.class, () -> new Board(9, 6));
    }

    @Test
    void newBoardIsFaceDownAndEachSymbolAppearsTwice() {
        Board board = new Board(4, 4);
        assertEquals(4, board.getRows());
        assertEquals(4, board.getColumns());
        assertEquals(0, board.getTurnCount());
        checkPairs(board);
    }

    @Test
    void randomDoesNotAlwaysPlaceCardsInTheSameOrder() {
        Set<String> corners = new HashSet<>();
        List<String> first = symbols(new Board(4, 4));
        boolean oneDiffers = false;
        for (int round = 0; round < 40; round++) {
            Board board = new Board(4, 4);
            checkPairs(board);
            corners.add(board.getCard(0, 0).getSymbol());
            if (!symbols(board).equals(first)) {
                oneDiffers = true;
            }
        }
        assertTrue(corners.size() > 1, "the top-left cell must not always be the same symbol");
        assertTrue(oneDiffers, "the dealt boards must not all be identical");
    }

    @Test
    void givenOrderPlacesSymbolsRowByRow() {
        Board board = TestBoards.small();
        assertEquals(List.of("B", "A", "A", "B"), symbols(board));
        Card first = board.getCard(0, 1);
        Card second = board.getCard(1, 0);
        assertEquals("A", first.getSymbol());
        assertEquals("A", second.getSymbol());
        assertNotSame(first, second);
    }

    @Test
    void getCardRejectsAPositionOutsideTheBoard() {
        Board board = TestBoards.small();
        assertThrows(IllegalArgumentException.class, () -> board.getCard(-1, 0));
        assertThrows(IllegalArgumentException.class, () -> board.getCard(0, -1));
        assertThrows(IllegalArgumentException.class, () -> board.getCard(2, 0));
        assertThrows(IllegalArgumentException.class, () -> board.getCard(0, 2));
    }

    private static void checkPairs(Board board) {
        int cells = board.getRows() * board.getColumns();
        Map<String, Integer> counts = new HashMap<>();
        int counted = 0;
        for (int row = 0; row < board.getRows(); row++) {
            for (int column = 0; column < board.getColumns(); column++) {
                Card card = board.getCard(row, column);
                assertFalse(card.isFaceUp(), "a card starts face down");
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
    }

    private static List<String> symbols(Board board) {
        List<String> symbols = new ArrayList<>();
        for (int row = 0; row < board.getRows(); row++) {
            for (int column = 0; column < board.getColumns(); column++) {
                symbols.add(board.getCard(row, column).getSymbol());
            }
        }
        return symbols;
    }
}
