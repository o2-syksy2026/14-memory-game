package memory;

/**
 * One card in the memory game.
 *
 * <p>
 * A card has a symbol, for example {@code "A"}, and knows whether it is face
 * up. A card does not know the board or the turns. The rules are in {@link Board}.
 */
public class Card {

    private final String symbol;
    private boolean faceUp;

    /**
     * Creates a face-down card.
     *
     * @param symbol the symbol shown when the card is face up
     * @throws IllegalArgumentException if {@code symbol} is {@code null} or blank
     */
    public Card(String symbol) {
        if (symbol == null || symbol.isBlank()) {
            throw new IllegalArgumentException("Symbol is missing.");
        }
        this.symbol = symbol;
    }

    /**
     * Returns the card's symbol.
     *
     * @return the symbol given to the constructor
     */
    public String getSymbol() {
        return symbol;
    }

    /**
     * Tells whether the card is face up.
     *
     * @return {@code true} if the card is face up
     */
    public boolean isFaceUp() {
        return faceUp;
    }

    /**
     * Turns the card face up. A second call does not change the card.
     */
    public void turnUp() {
        faceUp = true;
    }

    /**
     * Turns the card face down. A second call does not change the card.
     */
    public void turnDown() {
        faceUp = false;
    }
}
