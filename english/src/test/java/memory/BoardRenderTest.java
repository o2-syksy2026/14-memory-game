package memory;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

/**
 * Grades part 3: drawing the board as ASCII. The class is accepted only when
 * every test passes.
 */
@Timeout(10)
public class BoardRenderTest {

    @Test
    void faceDownTwoByTwoBoard() {
        Board board = new Board(2, 2);
        assertEquals(""
                + "  0 1\n"
                + "0 # #\n"
                + "1 # #\n", board.render());
    }

    @Test
    void faceDownFourByFourBoard() {
        Board board = new Board(4, 4);
        assertEquals(""
                + "  0 1 2 3\n"
                + "0 # # # #\n"
                + "1 # # # #\n"
                + "2 # # # #\n"
                + "3 # # # #\n", board.render());
    }

    @Test
    void faceDownSingleRow() {
        Board board = new Board(1, 2);
        assertEquals(""
                + "  0 1\n"
                + "0 # #\n", board.render());
    }

    @Test
    void oneFaceUpCardReplacesItsHash() {
        Board board = TestBoards.example();
        board.getCard(0, 2).turnUp();
        assertEquals(""
                + "  0 1 2 3\n"
                + "0 # # A #\n"
                + "1 # # # #\n"
                + "2 # # # #\n"
                + "3 # # # #\n", board.render());
    }

    @Test
    void twoFaceUpCardsMatchTheExample() {
        Board board = TestBoards.example();
        board.getCard(0, 0).turnUp();
        board.getCard(0, 2).turnUp();
        assertEquals(""
                + "  0 1 2 3\n"
                + "0 B # A #\n"
                + "1 # # # #\n"
                + "2 # # # #\n"
                + "3 # # # #\n", board.render());
    }

    @Test
    void matchedPairStaysVisibleInTheRender() {
        Board board = TestBoards.example();
        board.getCard(0, 2).turnUp();
        board.getCard(1, 1).turnUp();
        assertEquals(""
                + "  0 1 2 3\n"
                + "0 # # A #\n"
                + "1 # A # #\n"
                + "2 # # # #\n"
                + "3 # # # #\n", board.render());
    }

    @Test
    void gridShowsTurnedSymbolsBeforeResolving() {
        Board board = TestBoards.small();
        board.turnUp(0, 0);
        board.turnUp(0, 1);
        assertEquals(""
                + "  0 1\n"
                + "0 B A\n"
                + "1 # #\n", board.render());
        assertFalse(board.isMatch());
    }

    @Test
    void mismatchHidesSymbolsAfterResolution() {
        Board board = TestBoards.small();
        String beforeTurn = board.render();
        board.turnUp(0, 0);
        board.turnUp(0, 1);
        assertEquals(""
                + "  0 1\n"
                + "0 B A\n"
                + "1 # #\n", board.render());
        board.completeTurn();
        assertEquals(beforeTurn, board.render());
        assertEquals(""
                + "  0 1\n"
                + "0 # #\n"
                + "1 # #\n", board.render());
    }

    @Test
    void pairStaysOnTheGridAfterResolution() {
        Board board = TestBoards.small();
        board.turnUp(0, 1);
        board.turnUp(1, 0);
        String reveal = ""
                + "  0 1\n"
                + "0 # A\n"
                + "1 A #\n";
        assertEquals(reveal, board.render());
        board.completeTurn();
        assertEquals(reveal, board.render());
        assertFalse(board.render().contains("0 # #\n"));
    }

    @Test
    void allFaceUpShowsTheGivenSymbols() {
        Board board = TestBoards.example();
        for (int row = 0; row < board.getRows(); row++) {
            for (int column = 0; column < board.getColumns(); column++) {
                board.getCard(row, column).turnUp();
            }
        }
        assertEquals(""
                + "  0 1 2 3\n"
                + "0 B G A D\n"
                + "1 B A D E\n"
                + "2 C E G C\n"
                + "3 F H H F\n", board.render());
    }

    @Test
    void renderUsesTheSymbolOfTheFaceUpCard() {
        Board board = TestBoards.small();
        board.getCard(1, 0).turnUp();
        String symbol = board.getCard(1, 0).getSymbol();
        assertEquals(""
                + "  0 1\n"
                + "0 # #\n"
                + "1 " + symbol + " #\n", board.render());
    }
}
