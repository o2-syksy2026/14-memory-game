package memory;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Muistipelin lauta ja säännöt.
 *
 * <p>
 * Konstruktori luo korttiparit, sekoittaa ne ja asettaa ne ruudukkoon.
 * Pelaaja kääntää {@link #turnUp}-metodilla enintään kaksi kuvapuoli alaspäin
 * olevaa korttia. {@link #isMatch} kertoo, onko käännetty pari sama.
 * {@link #completeTurn} jättää parin auki tai kääntää kortit takaisin ja
 * kasvattaa vuorolaskuria. {@link #render} palauttaa laudan tekstinä.
 */
public class Board {

    /**
     * Merkki, jolla kuvapuoli alaspäin oleva kortti piirretään.
     */
    public static final char FACE_DOWN = '#';

    private final int rows;
    private final int columns;
    private final Card[][] cards;
    private final List<Position> pending = new ArrayList<>();
    private int turnCount;

    /**
     * Luo laudan ja sekoittaa kortit.
     *
     * <p>
     * Ruutuja on {@code rows * columns}. Määrän pitää olla parillinen, koska
     * jokaisella kortilla on pari. Rivejä ja sarakkeita on 1–9, jotta indeksit
     * mahtuvat yhteen merkkiin. Pareja on enintään 26, jotta symbolit ovat
     * kirjaimet A–Z.
     *
     * <p>
     * Ennen sekoitusta parit luodaan järjestyksessä A, A, B, B, C, C ja niin
     * edelleen. Sekoitus tehdään metodilla {@link #shuffle}. Sen jälkeen kortit
     * asetetaan riveittäin vasemmalta oikealle, ylimmältä riviltä alkaen.
     *
     * @param rows    rivien määrä, 1–9
     * @param columns sarakkeiden määrä, 1–9
     * @param random  sekoituksen satunnaislukugeneraattori, ei {@code null}
     * @throws IllegalArgumentException jos mitat eivät kelpaa, ruutuja on
     *                                  pariton määrä, pareja on yli 26 tai
     *                                  {@code random} on {@code null}
     */
    public Board(int rows, int columns, Random random) {
        if (rows < 1 || rows > 9 || columns < 1 || columns > 9) {
            throw new IllegalArgumentException("Rivien ja sarakkeiden määrän pitää olla välillä 1–9.");
        }
        if (random == null) {
            throw new IllegalArgumentException("Satunnaislukugeneraattori puuttuu.");
        }
        int cells = rows * columns;
        if (cells % 2 != 0) {
            throw new IllegalArgumentException("Kortteja pitää olla parillinen määrä.");
        }
        if (cells / 2 > 26) {
            throw new IllegalArgumentException("Pareja saa olla enintään 26.");
        }
        this.rows = rows;
        this.columns = columns;
        this.cards = new Card[rows][columns];

        List<Card> deck = new ArrayList<>();
        int pairs = cells / 2;
        for (int pair = 0; pair < pairs; pair++) {
            String symbol = String.valueOf((char) ('A' + pair));
            deck.add(new Card(symbol));
            deck.add(new Card(symbol));
        }
        shuffle(deck, random);
        int index = 0;
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                cards[row][column] = deck.get(index);
                index++;
            }
        }
    }

    /**
     * Sekoittaa listan Fisher–Yates-algoritmilla.
     *
     * <p>
     * Käy indeksi {@code i} arvosta {@code cards.size() - 1} alaspäin lukuun 1.
     * Vaihda kohdat {@code i} ja {@code random.nextInt(i + 1)} keskenään.
     * Silmukka päättyy, kun {@code i} on 1: {@code nextInt(0)} heittäisi
     * poikkeuksen, eikä viimeistä korttia tarvitse vaihtaa itsensä kanssa.
     * Sama siemen tuottaa saman järjestyksen, koska {@link Random} on
     * deterministinen.
     *
     * @param cards  sekoitettava lista, ei {@code null}
     * @param random satunnaislukugeneraattori, ei {@code null}
     * @throws IllegalArgumentException jos {@code cards} tai {@code random} on
     *                                  {@code null}
     */
    public static void shuffle(List<Card> cards, Random random) {
        if (cards == null) {
            throw new IllegalArgumentException("Korttilista puuttuu.");
        }
        if (random == null) {
            throw new IllegalArgumentException("Satunnaislukugeneraattori puuttuu.");
        }
        for (int i = cards.size() - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            Card held = cards.get(i);
            cards.set(i, cards.get(j));
            cards.set(j, held);
        }
    }

    /**
     * Palauttaa rivien määrän.
     *
     * @return rivien määrä
     */
    public int getRows() {
        return rows;
    }

    /**
     * Palauttaa sarakkeiden määrän.
     *
     * @return sarakkeiden määrä
     */
    public int getColumns() {
        return columns;
    }

    /**
     * Palauttaa tähän mennessä pelattujen vuorojen määrän.
     *
     * <p>
     * Vuoro lasketaan {@link #completeTurn}-metodissa. Pelin alussa tulos on 0.
     *
     * @return vuorojen määrä
     */
    public int getTurnCount() {
        return turnCount;
    }

    /**
     * Palauttaa laudalla olevan kortin.
     *
     * <p>
     * Paluuarvo on sama olio, joka on ruudukossa. Kutsujan tekemä
     * {@link Card#turnUp} näkyy siis myös laudalla. Peli kääntää kortit
     * {@link #turnUp}-metodilla, joka tarkistaa siirron.
     *
     * @param row    rivi, alkaen nollasta
     * @param column sarake, alkaen nollasta
     * @return ruudun kortti
     * @throws IllegalArgumentException jos rivi tai sarake on laudan ulkopuolella
     */
    public Card getCard(int row, int column) {
        checkBounds(row, column);
        return cards[row][column];
    }

    /**
     * Kääntää yhden kuvapuoli alaspäin olevan kortin kuvapuoli ylöspäin.
     *
     * <p>
     * Kesken olevaan vuoroon kuuluu enintään kaksi korttia. Tarkista tässä
     * järjestyksessä:
     *
     * <ol>
     * <li>Jos rivi tai sarake on laudan ulkopuolella, heitä
     * {@link IllegalArgumentException}.</li>
     * <li>Jos kortti on jo kuvapuoli ylöspäin, heitä
     * {@link IllegalArgumentException}.</li>
     * <li>Jos kaksi korttia odottaa jo {@link #completeTurn}-kutsua, heitä
     * {@link IllegalStateException}.</li>
     * </ol>
     *
     * Onnistunut kutsu kääntää kortin ja muistaa sen tämän vuoron kortiksi.
     *
     * @param row    rivi, alkaen nollasta
     * @param column sarake, alkaen nollasta
     * @throws IllegalArgumentException jos paikka on ulkopuolella tai kortti on
     *                                  jo kuvapuoli ylöspäin
     * @throws IllegalStateException    jos vuorossa on jo kaksi korttia
     */
    public void turnUp(int row, int column) {
        checkBounds(row, column);
        Card card = cards[row][column];
        if (card.isFaceUp()) {
            throw new IllegalArgumentException("Kortti on jo kuvapuoli ylöspäin.");
        }
        if (pending.size() >= 2) {
            throw new IllegalStateException("Päätä vuoro ennen uuden kortin kääntämistä.");
        }
        card.turnUp();
        pending.add(new Position(row, column));
    }

    /**
     * Kertoo, muodostavatko vuoron kaksi korttia parin.
     *
     * <p>
     * Tulos on {@code true} vain, kun vuorossa on tasan kaksi korttia ja niillä
     * on sama symboli. Muuten tulos on {@code false}, myös pelin alussa ja
     * {@link #completeTurn}-kutsun jälkeen.
     *
     * @return {@code true} jos auki oleva pari täsmää
     */
    public boolean isMatch() {
        if (pending.size() != 2) {
            return false;
        }
        String first = cardAt(pending.get(0)).getSymbol();
        String second = cardAt(pending.get(1)).getSymbol();
        return first.equals(second);
    }

    /**
     * Päättää vuoron.
     *
     * <p>
     * Vuorossa pitää olla tasan kaksi korttia. Jos ne eivät ole pari, käännä
     * molemmat takaisin kuvapuoli alaspäin. Jos ne ovat pari, jätä ne
     * kuvapuoli ylöspäin. Tyhjennä vuoron kortit ja kasvata vuorolaskuria
     * yhdellä. Pari ja huti kuluttavat kumpikin yhden vuoron.
     *
     * @throws IllegalStateException jos kortteja ei ole käännetty kahta
     */
    public void completeTurn() {
        if (pending.size() != 2) {
            throw new IllegalStateException("Käännä kaksi korttia ennen vuoron päättämistä.");
        }
        if (!isMatch()) {
            cardAt(pending.get(0)).turnDown();
            cardAt(pending.get(1)).turnDown();
        }
        pending.clear();
        turnCount++;
    }

    /**
     * Kertoo, onko jokainen pari löydetty.
     *
     * <p>
     * Peli on ohi, kun jokainen kortti on kuvapuoli ylöspäin eikä vuoro ole
     * kesken. Viimeisen parin kääntäminen ei siis vielä päätä peliä: vuoro
     * pitää päättää {@link #completeTurn}-metodilla.
     *
     * @return {@code true} jos kaikki kortit ovat auki ja vuoro ei ole kesken
     */
    public boolean isGameOver() {
        if (!pending.isEmpty()) {
            return false;
        }
        for (int row = 0; row < rows; row++) {
            for (int column = 0; column < columns; column++) {
                if (!cards[row][column].isFaceUp()) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * Palauttaa laudan tekstinä.
     *
     * <p>
     * Ensimmäisellä rivillä on kaksi välilyöntiä ja sarakkeiden indeksit
     * välilyönnillä erotettuna. Jokainen seuraava rivi alkaa rivin indeksillä.
     * Sen jälkeen tulevat ruudut välilyönnillä erotettuna. Kuvapuoli alaspäin
     * on {@link #FACE_DOWN}. Kuvapuoli ylöspäin on kortin symboli. Jokainen rivi
     * päättyy rivinvaihtoon, myös viimeinen.
     *
     * <p>
     * 2×2-lauta, kun kaikki kortit ovat kiinni:
     *
     * <pre>
     *   0 1
     * 0 # #
     * 1 # #
     * </pre>
     *
     * @return laudan teksti
     */
    public String render() {
        StringBuilder builder = new StringBuilder();
        builder.append("  ");
        for (int column = 0; column < columns; column++) {
            if (column > 0) {
                builder.append(' ');
            }
            builder.append(column);
        }
        builder.append('\n');
        for (int row = 0; row < rows; row++) {
            builder.append(row);
            for (int column = 0; column < columns; column++) {
                builder.append(' ');
                Card card = cards[row][column];
                if (card.isFaceUp()) {
                    builder.append(card.getSymbol());
                } else {
                    builder.append(FACE_DOWN);
                }
            }
            builder.append('\n');
        }
        return builder.toString();
    }

    private void checkBounds(int row, int column) {
        if (row < 0 || row >= rows || column < 0 || column >= columns) {
            throw new IllegalArgumentException("Rivi tai sarake on laudan ulkopuolella.");
        }
    }

    private Card cardAt(Position position) {
        return cards[position.row][position.column];
    }

    /**
     * Yhden auki olevan kortin paikka. Luokka on laudan yksityinen apu.
     */
    private static final class Position {
        private final int row;
        private final int column;

        private Position(int row, int column) {
            this.row = row;
            this.column = column;
        }
    }
}
