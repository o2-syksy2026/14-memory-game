package memory;

/**
 * Yksi muistipelin kortti.
 *
 * <p>
 * Kortilla on symboli, esimerkiksi {@code "A"}, ja tieto siitä, onko kuvapuoli
 * ylöspäin. Kortti ei tunne laudalle eikä vuoroja: sen voi kääntää, vaikka
 * pelin sääntö ei sitä sallisi. Säännöt ovat {@link Board}-luokassa.
 */
public class Card {

    private final String symbol;
    private boolean faceUp;

    /**
     * Luo kortin kuvapuoli alaspäin.
     *
     * @param symbol näkyvä merkki, kun kortti on kuvapuoli ylöspäin
     * @throws IllegalArgumentException jos {@code symbol} on {@code null} tai
     *                                  tyhjä, myös pelkkiä välilyöntejä
     */
    public Card(String symbol) {
        if (symbol == null || symbol.isBlank()) {
            throw new IllegalArgumentException("Symboli puuttuu.");
        }
        this.symbol = symbol;
    }

    /**
     * Palauttaa kortin symbolin.
     *
     * @return konstruktorissa annettu symboli
     */
    public String getSymbol() {
        return symbol;
    }

    /**
     * Kertoo, onko kuvapuoli ylöspäin.
     *
     * @return {@code true} jos kuvapuoli on ylöspäin
     */
    public boolean isFaceUp() {
        return faceUp;
    }

    /**
     * Kääntää kortin kuvapuoli ylöspäin. Jos se on jo ylöspäin, kortti ei muutu.
     */
    public void turnUp() {
        faceUp = true;
    }

    /**
     * Kääntää kortin kuvapuoli alaspäin. Jos se on jo alaspäin, kortti ei muutu.
     */
    public void turnDown() {
        faceUp = false;
    }
}
