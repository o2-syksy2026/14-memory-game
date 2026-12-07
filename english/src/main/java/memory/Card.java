package memory;

/**
 * One card in the memory game.
 *
 * <p>
 * A card has a symbol, for example {@code "A"}, and knows whether it is face
 * up. A card does not know the board or the turns. The rules are in {@link Board}.
 */
public class Card {

    // TODO: Add the fields:
    // - private final String symbol: the symbol shown when the card is face up,
    //   for example "A". Set in the constructor and not changed after that.
    // - private boolean faceUp: whether the card is face up.
    //   A new card is face down, so the initial value is false. Not final and not static.

    /**
     * Creates a face-down card.
     *
     * @param symbol the symbol shown when the card is face up
     * @throws IllegalArgumentException if {@code symbol} is {@code null} or blank
     */
    public Card(String symbol) {
        // TODO: If symbol is null, "" or only spaces (isBlank()), throw
        // IllegalArgumentException. Otherwise store the symbol.
        // A new card is face down: faceUp stays false.
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Returns the card's symbol.
     *
     * @return the symbol given to the constructor
     */
    public String getSymbol() {
        // TODO: Return the symbol field.
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Tells whether the card is face up.
     *
     * @return {@code true} if the card is face up
     */
    public boolean isFaceUp() {
        // TODO: Return the faceUp field.
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Turns the card face up. A second call does not change the card.
     */
    public void turnUp() {
        // TODO: Set faceUp to true. A second call does not turn the card back.
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Turns the card face down. A second call does not change the card.
     */
    public void turnDown() {
        // TODO: Set faceUp to false. A second call does not turn the card back.
        throw new UnsupportedOperationException("TODO");
    }
}
