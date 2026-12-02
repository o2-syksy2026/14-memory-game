package muistipeli;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.util.Random;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

/**
 * Arvioi osan 3: laudan ASCII-tulostuksen. Testiluokka hyväksytään vain, jos
 * sen kaikki testit menevät läpi.
 */
@Timeout(10)
public class LautaTulostusTesti {

    @Test
    void kiinniOlevaKaksiKertaaKaksiLauta() {
        Lauta lauta = new Lauta(2, 2, new Random(1));
        assertEquals(""
                + "  0 1\n"
                + "0 # #\n"
                + "1 # #\n", lauta.piirra());
    }

    @Test
    void kiinniOlevaNeljaKertaaNeljaLauta() {
        Lauta lauta = new Lauta(4, 4, new Random(7));
        assertEquals(""
                + "  0 1 2 3\n"
                + "0 # # # #\n"
                + "1 # # # #\n"
                + "2 # # # #\n"
                + "3 # # # #\n", lauta.piirra());
    }

    @Test
    void kiinniOlevaYksiRivi() {
        Lauta lauta = new Lauta(1, 2, new Random(5));
        assertEquals(""
                + "  0 1\n"
                + "0 # #\n", lauta.piirra());
    }

    @Test
    void yksiAukiOlevaKorttiKorvaaRistikon() {
        Lauta lauta = new Lauta(4, 4, new Random(7));
        lauta.haeKortti(0, 2).kaannaYlos();
        assertEquals(""
                + "  0 1 2 3\n"
                + "0 # # A #\n"
                + "1 # # # #\n"
                + "2 # # # #\n"
                + "3 # # # #\n", lauta.piirra());
    }

    @Test
    void kaksiAukiOlevaaKorttiaVastaaOhjeenRuutua() {
        Lauta lauta = new Lauta(4, 4, new Random(7));
        lauta.haeKortti(0, 0).kaannaYlos();
        lauta.haeKortti(0, 2).kaannaYlos();
        assertEquals(""
                + "  0 1 2 3\n"
                + "0 B # A #\n"
                + "1 # # # #\n"
                + "2 # # # #\n"
                + "3 # # # #\n", lauta.piirra());
    }

    @Test
    void loydettyPariPysyyNakyssaTulosteessa() {
        Lauta lauta = new Lauta(4, 4, new Random(7));
        lauta.haeKortti(0, 2).kaannaYlos();
        lauta.haeKortti(1, 1).kaannaYlos();
        assertEquals(""
                + "  0 1 2 3\n"
                + "0 # # A #\n"
                + "1 # A # #\n"
                + "2 # # # #\n"
                + "3 # # # #\n", lauta.piirra());
    }

    @Test
    void ennenRatkaisuaRuudukkoNayttaaKaannetytMerkit() {
        Lauta lauta = new Lauta(2, 2, new Random(1));
        lauta.kaannaYlos(0, 0);
        lauta.kaannaYlos(0, 1);
        assertEquals(""
                + "  0 1\n"
                + "0 B A\n"
                + "1 # #\n", lauta.piirra());
        assertFalse(lauta.onPari());
    }

    @Test
    void hutiPiilottaaMerkitRatkaisunJalkeen() {
        Lauta lauta = new Lauta(2, 2, new Random(1));
        String ennenVuoroa = lauta.piirra();
        lauta.kaannaYlos(0, 0);
        lauta.kaannaYlos(0, 1);
        assertEquals(""
                + "  0 1\n"
                + "0 B A\n"
                + "1 # #\n", lauta.piirra());
        lauta.paataVuoro();
        assertEquals(ennenVuoroa, lauta.piirra());
        assertEquals(""
                + "  0 1\n"
                + "0 # #\n"
                + "1 # #\n", lauta.piirra());
    }

    @Test
    void pariPysyyRuudukossaRatkaisunJalkeen() {
        Lauta lauta = new Lauta(2, 2, new Random(1));
        lauta.kaannaYlos(0, 1);
        lauta.kaannaYlos(1, 0);
        String paljastus = ""
                + "  0 1\n"
                + "0 # A\n"
                + "1 A #\n";
        assertEquals(paljastus, lauta.piirra());
        lauta.paataVuoro();
        assertEquals(paljastus, lauta.piirra());
        assertFalse(lauta.piirra().contains("0 # #\n"));
    }

    @Test
    void paljastettuLautaNayttaaSiemenen7Asetelman() {
        Lauta lauta = new Lauta(4, 4, new Random(7));
        for (int rivi = 0; rivi < lauta.haeRivit(); rivi++) {
            for (int sarake = 0; sarake < lauta.haeSarakkeet(); sarake++) {
                lauta.haeKortti(rivi, sarake).kaannaYlos();
            }
        }
        assertEquals(""
                + "  0 1 2 3\n"
                + "0 B G A D\n"
                + "1 B A D E\n"
                + "2 C E G C\n"
                + "3 F H H F\n", lauta.piirra());
    }

    @Test
    void tulostusKayttaaAukiOlevanKortinMerkkia() {
        Lauta lauta = new Lauta(2, 2, new Random(1));
        lauta.haeKortti(1, 0).kaannaYlos();
        String merkki = lauta.haeKortti(1, 0).haeMerkki();
        assertEquals(""
                + "  0 1\n"
                + "0 # #\n"
                + "1 " + merkki + " #\n", lauta.piirra());
    }
}
