package muistipeli;

/**
 * Yksi muistipelin kortti.
 *
 * <p>
 * Kortilla on merkki, esimerkiksi {@code "A"}, ja tieto siitä, onko kuvapuoli
 * ylöspäin. Kortti ei tunne lautaa eikä vuoroja. Säännöt ovat {@link Lauta}-luokassa.
 */
public class Kortti {

    private final String merkki;
    private boolean kuvapuoliYlos;

    /**
     * Luo kortin kuvapuoli alaspäin.
     *
     * @param merkki näkyvä merkki, kun kortti on kuvapuoli ylöspäin
     * @throws IllegalArgumentException jos {@code merkki} on {@code null} tai tyhjä
     */
    public Kortti(String merkki) {
        if (merkki == null || merkki.isBlank()) {
            throw new IllegalArgumentException("Symboli puuttuu.");
        }
        this.merkki = merkki;
    }

    /**
     * Palauttaa kortin merkin.
     *
     * @return konstruktorissa annettu merkki
     */
    public String haeMerkki() {
        return merkki;
    }

    /**
     * Kertoo, onko kuvapuoli ylöspäin.
     *
     * @return {@code true} jos kuvapuoli on ylöspäin
     */
    public boolean onkoKuvapuoliYlos() {
        return kuvapuoliYlos;
    }

    /**
     * Kääntää kortin kuvapuoli ylöspäin. Toinen kutsu ei muuta korttia.
     */
    public void kaannaYlos() {
        kuvapuoliYlos = true;
    }

    /**
     * Kääntää kortin kuvapuoli alaspäin. Toinen kutsu ei muuta korttia.
     */
    public void kaannaAlas() {
        kuvapuoliYlos = false;
    }
}
