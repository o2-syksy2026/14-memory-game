package muistipeli;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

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
        Lauta lauta = new Lauta(2, 2);
        assertEquals(""
                + "  1 2\n"
                + "1 # #\n"
                + "2 # #\n", lauta.piirra());
    }

    @Test
    void kiinniOlevaNeljaKertaaNeljaLauta() {
        Lauta lauta = new Lauta(4, 4);
        assertEquals(""
                + "  1 2 3 4\n"
                + "1 # # # #\n"
                + "2 # # # #\n"
                + "3 # # # #\n"
                + "4 # # # #\n", lauta.piirra());
    }

    @Test
    void kiinniOlevaYksiRivi() {
        Lauta lauta = new Lauta(1, 2);
        assertEquals(""
                + "  1 2\n"
                + "1 # #\n", lauta.piirra());
    }

    @Test
    void yksiAukiOlevaKorttiKorvaaRistikon() {
        Lauta lauta = TestiLaudat.esimerkki();
        lauta.haeKortti(0, 2).kaannaYlos();
        assertEquals(""
                + "  1 2 3 4\n"
                + "1 # # A #\n"
                + "2 # # # #\n"
                + "3 # # # #\n"
                + "4 # # # #\n", lauta.piirra());
    }

    @Test
    void kaksiAukiOlevaaKorttiaVastaaEsimerkkia() {
        Lauta lauta = TestiLaudat.esimerkki();
        lauta.haeKortti(0, 0).kaannaYlos();
        lauta.haeKortti(0, 2).kaannaYlos();
        assertEquals(""
                + "  1 2 3 4\n"
                + "1 B # A #\n"
                + "2 # # # #\n"
                + "3 # # # #\n"
                + "4 # # # #\n", lauta.piirra());
    }

    @Test
    void loydettyPariPysyyNakyssaTulosteessa() {
        Lauta lauta = TestiLaudat.esimerkki();
        lauta.haeKortti(0, 2).kaannaYlos();
        lauta.haeKortti(1, 1).kaannaYlos();
        assertEquals(""
                + "  1 2 3 4\n"
                + "1 # # A #\n"
                + "2 # A # #\n"
                + "3 # # # #\n"
                + "4 # # # #\n", lauta.piirra());
    }

    @Test
    void ennenRatkaisuaRuudukkoNayttaaKaannetytMerkit() {
        Lauta lauta = TestiLaudat.pieni();
        lauta.kaannaYlos(0, 0);
        lauta.kaannaYlos(0, 1);
        assertEquals(""
                + "  1 2\n"
                + "1 B A\n"
                + "2 # #\n", lauta.piirra());
        assertFalse(lauta.onPari());
    }

    @Test
    void hutiPiilottaaMerkitRatkaisunJalkeen() {
        Lauta lauta = TestiLaudat.pieni();
        String ennenVuoroa = lauta.piirra();
        lauta.kaannaYlos(0, 0);
        lauta.kaannaYlos(0, 1);
        assertEquals(""
                + "  1 2\n"
                + "1 B A\n"
                + "2 # #\n", lauta.piirra());
        lauta.paataVuoro();
        assertEquals(ennenVuoroa, lauta.piirra());
        assertEquals(""
                + "  1 2\n"
                + "1 # #\n"
                + "2 # #\n", lauta.piirra());
    }

    @Test
    void pariPysyyRuudukossaRatkaisunJalkeen() {
        Lauta lauta = TestiLaudat.pieni();
        lauta.kaannaYlos(0, 1);
        lauta.kaannaYlos(1, 0);
        String paljastus = ""
                + "  1 2\n"
                + "1 # A\n"
                + "2 A #\n";
        assertEquals(paljastus, lauta.piirra());
        lauta.paataVuoro();
        assertEquals(paljastus, lauta.piirra());
        assertFalse(lauta.piirra().contains("1 # #\n"));
    }

    @Test
    void kaikkiAukiNayttaaAnnetutMerkit() {
        Lauta lauta = TestiLaudat.esimerkki();
        for (int rivi = 0; rivi < lauta.haeRivit(); rivi++) {
            for (int sarake = 0; sarake < lauta.haeSarakkeet(); sarake++) {
                lauta.haeKortti(rivi, sarake).kaannaYlos();
            }
        }
        assertEquals(""
                + "  1 2 3 4\n"
                + "1 B G A D\n"
                + "2 B A D E\n"
                + "3 C E G C\n"
                + "4 F H H F\n", lauta.piirra());
    }

    @Test
    void tulostusKayttaaAukiOlevanKortinMerkkia() {
        Lauta lauta = TestiLaudat.pieni();
        lauta.haeKortti(1, 0).kaannaYlos();
        String merkki = lauta.haeKortti(1, 0).haeMerkki();
        assertEquals(""
                + "  1 2\n"
                + "1 # #\n"
                + "2 " + merkki + " #\n", lauta.piirra());
    }
}
