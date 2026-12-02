package muistipeli;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

/**
 * Arvioi osan 2: kortin kääntämisen, parin, hutivuoron, vuorolaskurin ja
 * virheelliset siirrot. Testiluokka hyväksytään vain, jos sen kaikki testit
 * menevät läpi.
 */
@Timeout(10)
public class PelisaannotTesti {

    @Test
    void yksiKorttiEiOlePariEikaPaataVuoroa() {
        Lauta lauta = new Lauta(2, 2, new Random(1));
        lauta.kaannaYlos(0, 0);
        assertTrue(lauta.haeKortti(0, 0).onkoKuvapuoliYlos());
        assertFalse(lauta.onPari());
        assertFalse(lauta.onPeliOhi());
        assertEquals(0, lauta.haeVuorot());
        assertThrows(IllegalStateException.class, lauta::paataVuoro);
        assertEquals(0, lauta.haeVuorot());
        assertTrue(lauta.haeKortti(0, 0).onkoKuvapuoliYlos());
    }

    @Test
    void pariJaaAukiJaKuluttaaYhdenVuoron() {
        Lauta lauta = new Lauta(2, 2, new Random(1));
        int[][] pari = sijainnit(lauta, "A");
        lauta.kaannaYlos(pari[0][0], pari[0][1]);
        lauta.kaannaYlos(pari[1][0], pari[1][1]);

        assertTrue(lauta.onPari());
        assertFalse(lauta.onPeliOhi());
        lauta.paataVuoro();

        assertFalse(lauta.onPari());
        assertTrue(lauta.haeKortti(pari[0][0], pari[0][1]).onkoKuvapuoliYlos());
        assertTrue(lauta.haeKortti(pari[1][0], pari[1][1]).onkoKuvapuoliYlos());
        assertEquals(1, lauta.haeVuorot());
        assertFalse(lauta.onPeliOhi());
    }

    @Test
    void hutiKaantaaMolemmatKortitKiinni() {
        Lauta lauta = new Lauta(2, 2, new Random(1));
        lauta.kaannaYlos(0, 0);
        lauta.kaannaYlos(0, 1);
        assertEquals("B", lauta.haeKortti(0, 0).haeMerkki());
        assertEquals("A", lauta.haeKortti(0, 1).haeMerkki());
        assertFalse(lauta.onPari());

        lauta.paataVuoro();

        assertFalse(lauta.haeKortti(0, 0).onkoKuvapuoliYlos());
        assertFalse(lauta.haeKortti(0, 1).onkoKuvapuoliYlos());
        assertFalse(lauta.haeKortti(1, 0).onkoKuvapuoliYlos());
        assertFalse(lauta.haeKortti(1, 1).onkoKuvapuoliYlos());
        assertEquals(1, lauta.haeVuorot());
        assertFalse(lauta.onPari());
        assertFalse(lauta.onPeliOhi());
    }

    @Test
    void hutinKortitVoiKaantaaUudelleen() {
        Lauta lauta = new Lauta(2, 2, new Random(1));
        lauta.kaannaYlos(0, 0);
        lauta.kaannaYlos(0, 1);
        lauta.paataVuoro();

        lauta.kaannaYlos(0, 0);
        lauta.kaannaYlos(1, 1);
        assertTrue(lauta.onPari());
        lauta.paataVuoro();
        assertTrue(lauta.haeKortti(0, 0).onkoKuvapuoliYlos());
        assertTrue(lauta.haeKortti(1, 1).onkoKuvapuoliYlos());
        assertEquals(2, lauta.haeVuorot());
    }

    @Test
    void taydellinenPeliPaattyyKunKaikkiParitOnLoydetty() {
        Lauta lauta = new Lauta(4, 4, new Random(7));
        for (char merkki = 'A'; merkki <= 'H'; merkki++) {
            int[][] pari = sijainnit(lauta, String.valueOf(merkki));
            lauta.kaannaYlos(pari[0][0], pari[0][1]);
            lauta.kaannaYlos(pari[1][0], pari[1][1]);
            assertTrue(lauta.onPari(), String.valueOf(merkki));
            assertFalse(lauta.onPeliOhi());
            lauta.paataVuoro();
        }
        assertTrue(lauta.onPeliOhi());
        assertEquals(8, lauta.haeVuorot());
        assertFalse(lauta.onPari());
    }

    @Test
    void hutiKasvattaaVuoromaaraaParejaSuuremmaksi() {
        Lauta lauta = new Lauta(2, 2, new Random(1));
        lauta.kaannaYlos(0, 0);
        lauta.kaannaYlos(0, 1);
        assertFalse(lauta.onPari());
        lauta.paataVuoro();

        lauta.kaannaYlos(0, 1);
        lauta.kaannaYlos(1, 0);
        assertTrue(lauta.onPari());
        lauta.paataVuoro();

        lauta.kaannaYlos(0, 0);
        lauta.kaannaYlos(1, 1);
        assertTrue(lauta.onPari());
        lauta.paataVuoro();

        assertTrue(lauta.onPeliOhi());
        assertEquals(3, lauta.haeVuorot());
    }

    @Test
    void yhdenParinLautaEiOleOhiEnnenVuoronPaattamista() {
        Lauta lauta = new Lauta(2, 1, new Random(5));
        lauta.kaannaYlos(0, 0);
        lauta.kaannaYlos(1, 0);
        assertTrue(lauta.onPari());
        assertFalse(lauta.onPeliOhi());
        lauta.paataVuoro();
        assertTrue(lauta.onPeliOhi());
        assertEquals(1, lauta.haeVuorot());
    }

    @Test
    void laudanUlkopuolinenSiirtoHylataanEikaMuutaMitaan() {
        Lauta lauta = new Lauta(2, 2, new Random(1));
        lauta.kaannaYlos(1, 0);
        assertThrows(IllegalArgumentException.class, () -> lauta.kaannaYlos(-1, 0));
        assertThrows(IllegalArgumentException.class, () -> lauta.kaannaYlos(0, -1));
        assertThrows(IllegalArgumentException.class, () -> lauta.kaannaYlos(2, 0));
        assertThrows(IllegalArgumentException.class, () -> lauta.kaannaYlos(0, 2));
        assertTrue(lauta.haeKortti(1, 0).onkoKuvapuoliYlos());
        assertFalse(lauta.haeKortti(0, 0).onkoKuvapuoliYlos());
        assertEquals(0, lauta.haeVuorot());
    }

    @Test
    void samanKortinKaantaminenKahdestiHylataan() {
        Lauta lauta = new Lauta(2, 2, new Random(1));
        lauta.kaannaYlos(0, 1);
        assertThrows(IllegalArgumentException.class, () -> lauta.kaannaYlos(0, 1));
        assertTrue(lauta.haeKortti(0, 1).onkoKuvapuoliYlos());
        assertFalse(lauta.onPari());
        assertEquals(0, lauta.haeVuorot());
    }

    @Test
    void avointaPariaEiVoiKaantaaUudelleen() {
        Lauta lauta = new Lauta(2, 2, new Random(1));
        lauta.kaannaYlos(0, 1);
        lauta.kaannaYlos(1, 0);
        lauta.paataVuoro();
        assertThrows(IllegalArgumentException.class, () -> lauta.kaannaYlos(0, 1));
        assertThrows(IllegalArgumentException.class, () -> lauta.kaannaYlos(1, 0));
        assertEquals(1, lauta.haeVuorot());
    }

    @Test
    void kolmasKorttiHylataanKunnesVuoroPaatetaan() {
        Lauta lauta = new Lauta(4, 4, new Random(7));
        lauta.kaannaYlos(0, 0);
        lauta.kaannaYlos(0, 1);
        assertThrows(IllegalStateException.class, () -> lauta.kaannaYlos(0, 3));
        assertThrows(IllegalArgumentException.class, () -> lauta.kaannaYlos(-1, 0));
        assertThrows(IllegalArgumentException.class, () -> lauta.kaannaYlos(0, 0));
        assertTrue(lauta.haeKortti(0, 0).onkoKuvapuoliYlos());
        assertTrue(lauta.haeKortti(0, 1).onkoKuvapuoliYlos());
        assertFalse(lauta.haeKortti(0, 3).onkoKuvapuoliYlos());
        assertEquals(0, lauta.haeVuorot());

        lauta.paataVuoro();
        assertFalse(lauta.haeKortti(0, 0).onkoKuvapuoliYlos());
        assertFalse(lauta.haeKortti(0, 1).onkoKuvapuoliYlos());
        lauta.kaannaYlos(0, 3);
        assertTrue(lauta.haeKortti(0, 3).onkoKuvapuoliYlos());
    }

    @Test
    void vuoronPaattaminenVaatiiKaksiKorttia() {
        Lauta lauta = new Lauta(2, 2, new Random(1));
        assertThrows(IllegalStateException.class, lauta::paataVuoro);
        lauta.kaannaYlos(0, 0);
        assertThrows(IllegalStateException.class, lauta::paataVuoro);
        assertEquals(0, lauta.haeVuorot());
        assertTrue(lauta.haeKortti(0, 0).onkoKuvapuoliYlos());
    }

    private static int[][] sijainnit(Lauta lauta, String merkki) {
        List<int[]> loydetyt = new ArrayList<>();
        for (int rivi = 0; rivi < lauta.haeRivit(); rivi++) {
            for (int sarake = 0; sarake < lauta.haeSarakkeet(); sarake++) {
                if (merkki.equals(lauta.haeKortti(rivi, sarake).haeMerkki())) {
                    loydetyt.add(new int[] {rivi, sarake});
                }
            }
        }
        assertEquals(2, loydetyt.size(), merkki);
        return new int[][] {loydetyt.get(0), loydetyt.get(1)};
    }
}
