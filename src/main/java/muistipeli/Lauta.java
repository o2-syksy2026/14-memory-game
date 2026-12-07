package muistipeli;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Muistipelin lauta ja säännöt.
 *
 * <p>
 * Julkinen konstruktori arpoo parien paikat oliolla {@link Random}.
 * Toinen konstruktori asettaa valmiin merkkijonon riveittäin. Sitä käyttävät
 * testit. Sekunnin odotus ei ole tässä luokassa: sen tekee {@link Paaohjelma}.
 */
public class Lauta {

    /**
     * Merkki, jolla kuvapuoli alaspäin oleva kortti piirretään.
     */
    public static final char KUVAPUOLI_ALAS = '#';

    // TODO: Lisää kentät. Yksikään niistä ei ole static.
    // - private final int rivit: rivien määrä, asetetaan konstruktorissa.
    // - private final int sarakkeet: sarakkeiden määrä, asetetaan konstruktorissa.
    // - private final Kortti[][] kortit: ruudukon kortit. Rivi on ensimmäinen indeksi.
    // - private int aukiOlevia: tässä vuorossa jo käännettyjen korttien määrä, 0, 1 tai 2.
    //   Alussa 0.
    // - private int ensimmaisenRivi ja private int ensimmaisenSarake: ensimmäisenä
    //   käännetyn kortin paikka, taulukon indekseinä nollasta alkaen.
    // - private int toisenRivi ja private int toisenSarake: toisena käännetyn kortin paikka.
    // - private int vuorolaskuri: päätettyjen vuorojen määrä. Alussa 0.

    /**
     * Luo laudan ja arpoo jokaiselle kortille vapaan paikan.
     *
     * <p>
     * Ruutuja on {@code rivit * sarakkeet}. Määrän pitää olla parillinen.
     * Rivejä ja sarakkeita on 1–9. Pareja on enintään 26, jotta merkit ovat A–Z.
     * Jokainen ajo arpoo paikat uudelleen, koska käytetään {@code new Random()}
     * ilman siementä.
     *
     * @param rivit rivien määrä, 1–9
     * @param sarakkeet sarakkeiden määrä, 1–9
     * @throws IllegalArgumentException jos mitat eivät kelpaa
     */
    public Lauta(int rivit, int sarakkeet) {
        // TODO: Kutsu ensin tarkistaKoko. Tallenna rivit ja sarakkeet ja luo
        // kortit-taulukko. Pareja on rivit * sarakkeet / 2. Pari 0 on "A",
        // pari 1 on "B" ja niin edelleen: (char) ('A' + pariIndeksi).
        // Laita jokainen merkki pakkaan kahdesti. Kerää kaikki paikat listaan
        // int[] { rivi, sarake }. Arvo new Random() -oliolla, ilman siementä,
        // vapaa paikka ja poista se listasta, jotta samaan ruutuun ei tule
        // kahta korttia. Sijoita ruutuun new Kortti(merkki). Jokainen kortti
        // alkaa kiinni. Kahdella arvotulla laudalla ei saa aina olla sama järjestys.
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Luo laudan valmiilla merkeillä, riveittäin vasemmalta oikealle.
     * Testit käyttävät tätä, jotta ruudut ovat aina samat. Älä muuta tätä.
     *
     * @param rivit rivien määrä, 1–9
     * @param sarakkeet sarakkeiden määrä, 1–9
     * @param merkit ruutujen merkit, pituus {@code rivit * sarakkeet}
     * @throws IllegalArgumentException jos mitat tai taulukko eivät kelpaa
     */
    Lauta(int rivit, int sarakkeet, String[] merkit) {
        // TODO: Kutsu tarkistaKoko. Jos merkit on null tai sen pituus ei ole
        // rivit * sarakkeet, heitä IllegalArgumentException viestillä
        // "Merkkejä pitää olla yhtä monta kuin ruutuja."
        // Tallenna mitat, luo kortit-taulukko ja aseta merkit riveittäin
        // vasemmalta oikealle: new Kortti jokaiselle merkille.
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Palauttaa rivien määrän.
     *
     * @return rivien määrä
     */
    public int haeRivit() {
        // TODO: Palauta kenttä rivit.
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Palauttaa sarakkeiden määrän.
     *
     * @return sarakkeiden määrä
     */
    public int haeSarakkeet() {
        // TODO: Palauta kenttä sarakkeet.
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Palauttaa pelattujen vuorojen määrän. Pelin alussa tulos on 0.
     *
     * @return vuorojen määrä
     */
    public int haeVuorot() {
        // TODO: Palauta kenttä vuorolaskuri. Uudella laudalla se on 0.
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Palauttaa laudalla olevan kortin.
     *
     * @param rivi rivi, alkaen nollasta
     * @param sarake sarake, alkaen nollasta
     * @return ruudun kortti
     * @throws IllegalArgumentException jos paikka on laudan ulkopuolella
     */
    public Kortti haeKortti(int rivi, int sarake) {
        // TODO: Kutsu tarkistaRajat ja palauta kortit[rivi][sarake].
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Kääntää yhden kiinni olevan kortin auki.
     *
     * <p>
     * Tarkista tässä järjestyksessä: paikka laudalla, kortti ei ole jo auki,
     * ja auki on alle kaksi korttia. Metodi ei odota eikä tulosta.
     *
     * @param rivi rivi, alkaen nollasta
     * @param sarake sarake, alkaen nollasta
     * @throws IllegalArgumentException jos paikka on ulkona tai kortti on jo auki
     * @throws IllegalStateException jos kaksi korttia odottaa jo vuoron päättämistä
     */
    public void kaannaYlos(int rivi, int sarake) {
        // TODO: Tee nämä tässä järjestyksessä, äläkä tulosta tai odota.
        // 1. Kutsu tarkistaRajat. Ulkopuolinen paikka heittää IllegalArgumentException
        //    eikä muuta lautaa.
        // 2. Hae kortti. Jos se on jo auki, heitä IllegalArgumentException viestillä
        //    "Kortti on jo kuvapuoli ylöspäin." Löydettyä paria ei saa kääntää uudelleen.
        //    Hutin jälkeen kiinni kääntynyttä korttia saa.
        // 3. Jos aukiOlevia on jo 2, heitä IllegalStateException viestillä
        //    "Päätä vuoro ennen uuden kortin kääntämistä."
        // 4. Käännä kortti ylös.
        // 5. Jos aukiOlevia on 0, tallenna paikka ensimmäisen kortin kenttiin.
        //    Muuten tallenna se toisen kortin kenttiin.
        // 6. Kasvata aukiOlevia yhdellä.
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Kertoo, ovatko vuoron kaksi korttia sama merkki.
     *
     * @return {@code true} vain kun auki on tasan kaksi korttia ja merkit täsmäävät
     */
    public boolean onPari() {
        // TODO: Jos aukiOlevia ei ole 2, palauta false. Muuten vertaa kahden
        // auki olevan kortin haeMerkki()-tuloksia ja palauta true vain, jos ne ovat samat.
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Päättää vuoron. Pari jää auki. Huti kääntää molemmat kiinni.
     * Vuorolaskuri kasvaa yhdellä.
     *
     * @throws IllegalStateException jos auki ei ole kahta korttia
     */
    public void paataVuoro() {
        // TODO: Jos auki ei ole kahta korttia, heitä IllegalStateException viestillä
        // "Käännä kaksi korttia ennen vuoron päättämistä." Vuorolaskuri ei kasva.
        // Jos onPari() on epätosi, käännä molemmat kortit kiinni. Pari jää auki.
        // Aseta aukiOlevia nollaksi ja kasvata vuorolaskuri yhdellä.
        // Yksi huti ja sen jälkeen löydetyt parit kuluttavat yhden vuoron enemmän kuin pareja on.
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Kertoo, onko jokainen pari löydetty eikä vuoro ole kesken.
     *
     * @return {@code true} jos kaikki kortit ovat auki ja {@code aukiOlevia} on 0
     */
    public boolean onPeliOhi() {
        // TODO: Jos aukiOlevia ei ole 0, palauta false, vaikka kaikki kortit olisivat auki.
        // Muuten käy kaikki ruudut. Jos jonkin kortin kuvapuoli ei ole ylhäällä, palauta false.
        // Jos jokainen kortti on auki, palauta true.
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Palauttaa laudan tekstinä. Ei tulosta mitään.
     *
     * <p>
     * Ensimmäinen rivi on kaksi välilyöntiä ja sarakkeiden numerot.
     * Sen jälkeen yksi rivi jokaista lautaa kohti. Pelaajalle näytettävät
     * rivi- ja sarakenumerot alkavat ykkösestä, vaikka indeksit alkavat nollasta. Kiinni oleva ruutu on
     * {@link #KUVAPUOLI_ALAS}. Jokainen rivi päättyy rivinvaihtoon.
     *
     * @return laudan teksti
     */
    public String piirra() {
        // TODO: Palauta merkkijono, älä kutsu System.out. Numerot ovat 1-pohjaisia
        // (indeksi + 1), vaikka taulukko on 0-pohjainen. Ensimmäinen rivi on kaksi
        // välilyöntiä ja sarakkeiden numerot välilyönnillä erotettuna. Jokainen
        // seuraava rivi alkaa rivin numerolla. Ruudun edessä on välilyönti.
        // Auki olevaan ruutuun tulee kortin merkki, kiinni olevaan KUVAPUOLI_ALAS (#).
        // Jokainen rivi, myös viimeinen, päättyy rivinvaihtoon.
        // Esimerkki 2×2-laudasta, kun kaikki ovat kiinni:
        // "  1 2\n1 # #\n2 # #\n"
        throw new UnsupportedOperationException("TODO");
    }

    private static void tarkistaKoko(int rivit, int sarakkeet) {
        // TODO: Heitä IllegalArgumentException, jos rivit tai sarakkeet ei ole 1–9
        // ("Rivien ja sarakkeiden määrän pitää olla välillä 1–9."),
        // jos ruutuja on pariton määrä ("Kortteja pitää olla parillinen määrä.")
        // tai jos pareja olisi yli 26 ("Pareja saa olla enintään 26.").
        throw new UnsupportedOperationException("TODO");
    }

    private void tarkistaRajat(int rivi, int sarake) {
        // TODO: Jos rivi tai sarake on negatiivinen tai vähintään laudan koko,
        // heitä IllegalArgumentException viestillä "Rivi tai sarake on laudan ulkopuolella."
        throw new UnsupportedOperationException("TODO");
    }
}
