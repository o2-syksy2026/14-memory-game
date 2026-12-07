package memory;

/**
 * Fixed boards for the tests. Symbols are placed in the given order, not at random.
 */
final class TestBoards {

    private TestBoards() {
    }

    /**
     * A 2×2 board:
     *
     * <pre>
     * B A
     * A B
     * </pre>
     */
    static Board small() {
        return new Board(2, 2, new String[] { "B", "A", "A", "B" });
    }

    /**
     * The 4×4 example, in the same order as the pictures in the instructions.
     */
    static Board example() {
        return new Board(4, 4, new String[] {
            "B", "G", "A", "D",
            "B", "A", "D", "E",
            "C", "E", "G", "C",
            "F", "H", "H", "F"
        });
    }
}
