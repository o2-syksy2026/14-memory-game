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

    private final int rivit;
    private final int sarakkeet;
    private final Kortti[][] kortit;
    private int aukiOlevia;
    private int ensimmaisenRivi;
    private int ensimmaisenSarake;
    private int toisenRivi;
    private int toisenSarake;
    private int vuorolaskuri;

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
        tarkistaKoko(rivit, sarakkeet);
        this.rivit = rivit;
        this.sarakkeet = sarakkeet;
        this.kortit = new Kortti[rivit][sarakkeet];

        // Vaihe 1: lasketaan parien maara = rivit*sarakkeet/2
        int parienMaara = rivit * sarakkeet / 2;

        // Vaihe 2: valitaan merkit
        // Vaihe 3: lisataan jokainen merkki listaan kahdesti
        List<String> pakka = new ArrayList<>();
        for (int pariIndeksi = 0; pariIndeksi < parienMaara; pariIndeksi++) {
            String merkki = String.valueOf((char) ('A' + pariIndeksi));
            pakka.add(merkki);
            pakka.add(merkki);
        }

        // Vaihe 4: arvotaan vapaa paikka Random-oliolla (new Random() ja nextInt)
        List<int[]> vapaat = new ArrayList<>();
        for (int rivi = 0; rivi < rivit; rivi++) {
            for (int sarake = 0; sarake < sarakkeet; sarake++) {
                vapaat.add(new int[] { rivi, sarake });
            }
        }
        Random arpa = new Random();

        // Vaihe 5: sijoitetaan kortit ruudukkoon
        for (String merkki : pakka) {
            int arvottu = arpa.nextInt(vapaat.size());
            int[] paikka = vapaat.remove(arvottu);
            kortit[paikka[0]][paikka[1]] = new Kortti(merkki);
        }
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
        tarkistaKoko(rivit, sarakkeet);
        if (merkit == null || merkit.length != rivit * sarakkeet) {
            throw new IllegalArgumentException("Merkkejä pitää olla yhtä monta kuin ruutuja.");
        }
        this.rivit = rivit;
        this.sarakkeet = sarakkeet;
        this.kortit = new Kortti[rivit][sarakkeet];
        int indeksi = 0;
        for (int rivi = 0; rivi < rivit; rivi++) {
            for (int sarake = 0; sarake < sarakkeet; sarake++) {
                kortit[rivi][sarake] = new Kortti(merkit[indeksi]);
                indeksi++;
            }
        }
    }

    /**
     * Palauttaa rivien määrän.
     *
     * @return rivien määrä
     */
    public int haeRivit() {
        return rivit;
    }

    /**
     * Palauttaa sarakkeiden määrän.
     *
     * @return sarakkeiden määrä
     */
    public int haeSarakkeet() {
        return sarakkeet;
    }

    /**
     * Palauttaa pelattujen vuorojen määrän. Pelin alussa tulos on 0.
     *
     * @return vuorojen määrä
     */
    public int haeVuorot() {
        return vuorolaskuri;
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
        tarkistaRajat(rivi, sarake);
        return kortit[rivi][sarake];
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
        tarkistaRajat(rivi, sarake);
        Kortti kortti = kortit[rivi][sarake];
        if (kortti.onkoKuvapuoliYlos()) {
            throw new IllegalArgumentException("Kortti on jo kuvapuoli ylöspäin.");
        }
        if (aukiOlevia >= 2) {
            throw new IllegalStateException("Päätä vuoro ennen uuden kortin kääntämistä.");
        }
        kortti.kaannaYlos();
        if (aukiOlevia == 0) {
            ensimmaisenRivi = rivi;
            ensimmaisenSarake = sarake;
        } else {
            toisenRivi = rivi;
            toisenSarake = sarake;
        }
        aukiOlevia++;
    }

    /**
     * Kertoo, ovatko vuoron kaksi korttia sama merkki.
     *
     * @return {@code true} vain kun auki on tasan kaksi korttia ja merkit täsmäävät
     */
    public boolean onPari() {
        if (aukiOlevia != 2) {
            return false;
        }
        String ensimmainen = kortit[ensimmaisenRivi][ensimmaisenSarake].haeMerkki();
        String toinen = kortit[toisenRivi][toisenSarake].haeMerkki();
        return ensimmainen.equals(toinen);
    }

    /**
     * Päättää vuoron. Pari jää auki. Huti kääntää molemmat kiinni.
     * Vuorolaskuri kasvaa yhdellä.
     *
     * @throws IllegalStateException jos auki ei ole kahta korttia
     */
    public void paataVuoro() {
        if (aukiOlevia != 2) {
            throw new IllegalStateException("Käännä kaksi korttia ennen vuoron päättämistä.");
        }
        if (!onPari()) {
            kortit[ensimmaisenRivi][ensimmaisenSarake].kaannaAlas();
            kortit[toisenRivi][toisenSarake].kaannaAlas();
        }
        aukiOlevia = 0;
        vuorolaskuri++;
    }

    /**
     * Kertoo, onko jokainen pari löydetty eikä vuoro ole kesken.
     *
     * @return {@code true} jos kaikki kortit ovat auki ja {@code aukiOlevia} on 0
     */
    public boolean onPeliOhi() {
        if (aukiOlevia != 0) {
            return false;
        }
        for (int rivi = 0; rivi < rivit; rivi++) {
            for (int sarake = 0; sarake < sarakkeet; sarake++) {
                if (!kortit[rivi][sarake].onkoKuvapuoliYlos()) {
                    return false;
                }
            }
        }
        return true;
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
        StringBuilder rakentaja = new StringBuilder();
        rakentaja.append("  ");
        for (int sarake = 0; sarake < sarakkeet; sarake++) {
            if (sarake > 0) {
                rakentaja.append(' ');
            }
            rakentaja.append(sarake + 1);
        }
        rakentaja.append('\n');
        for (int rivi = 0; rivi < rivit; rivi++) {
            rakentaja.append(rivi + 1);
            for (int sarake = 0; sarake < sarakkeet; sarake++) {
                rakentaja.append(' ');
                Kortti kortti = kortit[rivi][sarake];
                if (kortti.onkoKuvapuoliYlos()) {
                    rakentaja.append(kortti.haeMerkki());
                } else {
                    rakentaja.append(KUVAPUOLI_ALAS);
                }
            }
            rakentaja.append('\n');
        }
        return rakentaja.toString();
    }

    private static void tarkistaKoko(int rivit, int sarakkeet) {
        if (rivit < 1 || rivit > 9 || sarakkeet < 1 || sarakkeet > 9) {
            throw new IllegalArgumentException("Rivien ja sarakkeiden määrän pitää olla välillä 1–9.");
        }
        int ruutuja = rivit * sarakkeet;
        if (ruutuja % 2 != 0) {
            throw new IllegalArgumentException("Kortteja pitää olla parillinen määrä.");
        }
        if (ruutuja / 2 > 26) {
            throw new IllegalArgumentException("Pareja saa olla enintään 26.");
        }
    }

    private void tarkistaRajat(int rivi, int sarake) {
        if (rivi < 0 || rivi >= rivit || sarake < 0 || sarake >= sarakkeet) {
            throw new IllegalArgumentException("Rivi tai sarake on laudan ulkopuolella.");
        }
    }
}
