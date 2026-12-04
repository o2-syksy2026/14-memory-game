package memory;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

/**
 * Grades part 2: turning a card, a pair, a miss, the turn count, and invalid
 * moves. The class is accepted only when every test passes.
 */
@Timeout(10)
public class GameRulesTest {

    @Test
    void oneCardIsNotAMatchAndDoesNotEndTheTurn() {
        Board board = TestBoards.small();
        board.turnUp(0, 0);
        assertTrue(board.getCard(0, 0).isFaceUp());
        assertFalse(board.isMatch());
        assertFalse(board.isGameOver());
        assertEquals(0, board.getTurnCount());
        assertThrows(IllegalStateException.class, board::completeTurn);
        assertEquals(0, board.getTurnCount());
        assertTrue(board.getCard(0, 0).isFaceUp());
    }

    @Test
    void matchingPairStaysOpenAndCountsAsOneTurn() {
        Board board = TestBoards.small();
        int[][] pair = positions(board, "A");
        board.turnUp(pair[0][0], pair[0][1]);
        board.turnUp(pair[1][0], pair[1][1]);

        assertTrue(board.isMatch());
        assertFalse(board.isGameOver());
        board.completeTurn();

        assertFalse(board.isMatch());
        assertTrue(board.getCard(pair[0][0], pair[0][1]).isFaceUp());
        assertTrue(board.getCard(pair[1][0], pair[1][1]).isFaceUp());
        assertEquals(1, board.getTurnCount());
        assertFalse(board.isGameOver());
    }

    @Test
    void mismatchTurnsBothCardsBack() {
        Board board = TestBoards.small();
        board.turnUp(0, 0);
        board.turnUp(0, 1);
        assertEquals("B", board.getCard(0, 0).getSymbol());
        assertEquals("A", board.getCard(0, 1).getSymbol());
        assertFalse(board.isMatch());

        board.completeTurn();

        assertFalse(board.getCard(0, 0).isFaceUp());
        assertFalse(board.getCard(0, 1).isFaceUp());
        assertFalse(board.getCard(1, 0).isFaceUp());
        assertFalse(board.getCard(1, 1).isFaceUp());
        assertEquals(1, board.getTurnCount());
        assertFalse(board.isMatch());
        assertFalse(board.isGameOver());
    }

    @Test
    void cardsFromAMismatchCanBeTurnedAgain() {
        Board board = TestBoards.small();
        board.turnUp(0, 0);
        board.turnUp(0, 1);
        board.completeTurn();

        board.turnUp(0, 0);
        board.turnUp(1, 1);
        assertTrue(board.isMatch());
        board.completeTurn();
        assertTrue(board.getCard(0, 0).isFaceUp());
        assertTrue(board.getCard(1, 1).isFaceUp());
        assertEquals(2, board.getTurnCount());
    }

    @Test
    void perfectGameEndsAfterEveryPairIsFound() {
        Board board = TestBoards.example();
        for (char symbol = 'A'; symbol <= 'H'; symbol++) {
            int[][] pair = positions(board, String.valueOf(symbol));
            board.turnUp(pair[0][0], pair[0][1]);
            board.turnUp(pair[1][0], pair[1][1]);
            assertTrue(board.isMatch(), String.valueOf(symbol));
            assertFalse(board.isGameOver());
            board.completeTurn();
        }
        assertTrue(board.isGameOver());
        assertEquals(8, board.getTurnCount());
        assertFalse(board.isMatch());
    }

    @Test
    void aMistakeIncreasesTheTurnCountAboveTheNumberOfPairs() {
        Board board = TestBoards.small();
        board.turnUp(0, 0);
        board.turnUp(0, 1);
        assertFalse(board.isMatch());
        board.completeTurn();

        board.turnUp(0, 1);
        board.turnUp(1, 0);
        assertTrue(board.isMatch());
        board.completeTurn();

        board.turnUp(0, 0);
        board.turnUp(1, 1);
        assertTrue(board.isMatch());
        board.completeTurn();

        assertTrue(board.isGameOver());
        assertEquals(3, board.getTurnCount());
    }

    @Test
    void singlePairBoardIsNotOverUntilTheTurnIsCompleted() {
        Board board = new Board(2, 1, new String[] { "A", "A" });
        board.turnUp(0, 0);
        board.turnUp(1, 0);
        assertTrue(board.isMatch());
        assertFalse(board.isGameOver());
        board.completeTurn();
        assertTrue(board.isGameOver());
        assertEquals(1, board.getTurnCount());
    }

    @Test
    void outOfRangeMoveIsRejectedAndChangesNothing() {
        Board board = TestBoards.small();
        board.turnUp(1, 0);
        assertThrows(IllegalArgumentException.class, () -> board.turnUp(-1, 0));
        assertThrows(IllegalArgumentException.class, () -> board.turnUp(0, -1));
        assertThrows(IllegalArgumentException.class, () -> board.turnUp(2, 0));
        assertThrows(IllegalArgumentException.class, () -> board.turnUp(0, 2));
        assertTrue(board.getCard(1, 0).isFaceUp());
        assertFalse(board.getCard(0, 0).isFaceUp());
        assertEquals(0, board.getTurnCount());
    }

    @Test
    void turningTheSameCardTwiceIsRejected() {
        Board board = TestBoards.small();
        board.turnUp(0, 1);
        assertThrows(IllegalArgumentException.class, () -> board.turnUp(0, 1));
        assertTrue(board.getCard(0, 1).isFaceUp());
        assertFalse(board.isMatch());
        assertEquals(0, board.getTurnCount());
    }

    @Test
    void anOpenPairCannotBeTurnedAgain() {
        Board board = TestBoards.small();
        board.turnUp(0, 1);
        board.turnUp(1, 0);
        board.completeTurn();
        assertThrows(IllegalArgumentException.class, () -> board.turnUp(0, 1));
        assertThrows(IllegalArgumentException.class, () -> board.turnUp(1, 0));
        assertEquals(1, board.getTurnCount());
    }

    @Test
    void aThirdCardIsRejectedUntilTheTurnIsCompleted() {
        Board board = TestBoards.small();
        board.turnUp(0, 0);
        board.turnUp(0, 1);
        assertThrows(IllegalStateException.class, () -> board.turnUp(1, 1));
        assertThrows(IllegalArgumentException.class, () -> board.turnUp(-1, 0));
        assertThrows(IllegalArgumentException.class, () -> board.turnUp(0, 0));
        assertTrue(board.getCard(0, 0).isFaceUp());
        assertTrue(board.getCard(0, 1).isFaceUp());
        assertFalse(board.getCard(1, 1).isFaceUp());
        assertEquals(0, board.getTurnCount());

        board.completeTurn();
        assertFalse(board.getCard(0, 0).isFaceUp());
        assertFalse(board.getCard(0, 1).isFaceUp());
        board.turnUp(1, 1);
        assertTrue(board.getCard(1, 1).isFaceUp());
    }

    @Test
    void completeTurnRequiresTwoCards() {
        Board board = TestBoards.small();
        assertThrows(IllegalStateException.class, board::completeTurn);
        board.turnUp(0, 0);
        assertThrows(IllegalStateException.class, board::completeTurn);
        assertEquals(0, board.getTurnCount());
        assertTrue(board.getCard(0, 0).isFaceUp());
    }

    private static int[][] positions(Board board, String symbol) {
        List<int[]> found = new ArrayList<>();
        for (int row = 0; row < board.getRows(); row++) {
            for (int column = 0; column < board.getColumns(); column++) {
                if (symbol.equals(board.getCard(row, column).getSymbol())) {
                    found.add(new int[] { row, column });
                }
            }
        }
        assertEquals(2, found.size(), symbol);
        return new int[][] { found.get(0), found.get(1) };
    }
}
