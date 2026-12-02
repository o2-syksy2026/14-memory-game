package muistipeli;

/**
 * Testien vakiolaudat. Merkit asetetaan annetussa järjestyksessä, ei arvalla.
 */
final class TestiLaudat {

    private TestiLaudat() {
    }

    /**
     * 2×2-lauta:
     *
     * <pre>
     * B A
     * A B
     * </pre>
     */
    static Lauta pieni() {
        return new Lauta(2, 2, new String[] { "B", "A", "A", "B" });
    }

    /**
     * 4×4-esimerkki, sama järjestys kuin ohjeen kuvissa.
     */
    static Lauta esimerkki() {
        return new Lauta(4, 4, new String[] {
            "B", "G", "A", "D",
            "B", "A", "D", "E",
            "C", "E", "G", "C",
            "F", "H", "H", "F"
        });
    }
}
