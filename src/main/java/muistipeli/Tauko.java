package muistipeli;

/**
 * Odotus yhden vuoron aikana.
 *
 * <p>
 * Oikea peli antaa tauoksi {@link Paaohjelma#nuku}, joka kutsuu
 * {@link Thread#sleep(long)}. Testit antavat toteutuksen, joka ei odota,
 * jotta yksikkötesti ei nuku sekuntia joka vuorolla.
 */
@FunctionalInterface
public interface Tauko {

    /**
     * Odota annetun ajan.
     *
     * @param millisekunnit odotuksen pituus millisekunteina
     * @throws InterruptedException jos odotus keskeytetään
     */
    void odota(long millisekunnit) throws InterruptedException;
}
