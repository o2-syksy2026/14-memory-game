package muistipeli;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

/**
 * Arvioi osan 1: kortin, laudan luonnin ja Fisher–Yates-sekoituksen.
 * Testiluokka hyväksytään vain, jos sen kaikki testit menevät läpi.
 */
@Timeout(10)
public class LautaAlustusTesti {

    @Test
    void korttiSailytaaMerkinJaAlkaaKiinni() {
        Kortti kortti = new Kortti("A");
        assertEquals("A", kortti.haeMerkki());
        assertFalse(kortti.onkoKuvapuoliYlos());
    }

    @Test
    void korttiKaantyyYlosJaAlas() {
        Kortti kortti = new Kortti("B");
        kortti.kaannaYlos();
        assertTrue(kortti.onkoKuvapuoliYlos());
        assertEquals("B", kortti.haeMerkki());

        kortti.kaannaYlos();
        assertTrue(kortti.onkoKuvapuoliYlos());

        kortti.kaannaAlas();
        assertFalse(kortti.onkoKuvapuoliYlos());
        kortti.kaannaAlas();
        assertFalse(kortti.onkoKuvapuoliYlos());
    }

    @Test
    void korttiHylkaaPuuttuvanMerkin() {
        assertThrows(IllegalArgumentException.class, () -> new Kortti(null));
        assertThrows(IllegalArgumentException.class, () -> new Kortti(""));
        assertThrows(IllegalArgumentException.class, () -> new Kortti("   "));
    }

    @Test
    void konstruktoriHylkaaVaaratMitatJaPuuttuvanSatunnaisen() {
        Random satunnainen = new Random(1);
        assertThrows(IllegalArgumentException.class, () -> new Lauta(0, 4, satunnainen));
        assertThrows(IllegalArgumentException.class, () -> new Lauta(4, 0, satunnainen));
        assertThrows(IllegalArgumentException.class, () -> new Lauta(-1, 2, satunnainen));
        assertThrows(IllegalArgumentException.class, () -> new Lauta(2, -1, satunnainen));
        assertThrows(IllegalArgumentException.class, () -> new Lauta(10, 2, satunnainen));
        assertThrows(IllegalArgumentException.class, () -> new Lauta(2, 10, satunnainen));
        assertThrows(IllegalArgumentException.class, () -> new Lauta(3, 3, satunnainen));
        assertThrows(IllegalArgumentException.class, () -> new Lauta(1, 1, satunnainen));
        assertThrows(IllegalArgumentException.class, () -> new Lauta(9, 6, satunnainen));
        assertThrows(IllegalArgumentException.class, () -> new Lauta(2, 2, null));
    }

    @Test
    void uusiLautaOnKiinniJaJokainenMerkkiEsiintyyKahdesti() {
        Lauta lauta = new Lauta(4, 4, new Random(7));
        assertEquals(4, lauta.haeRivit());
        assertEquals(4, lauta.haeSarakkeet());
        assertEquals(0, lauta.haeVuorot());

        Map<String, Integer> maarat = new HashMap<>();
        for (int rivi = 0; rivi < lauta.haeRivit(); rivi++) {
            for (int sarake = 0; sarake < lauta.haeSarakkeet(); sarake++) {
                Kortti kortti = lauta.haeKortti(rivi, sarake);
                assertFalse(kortti.onkoKuvapuoliYlos(), "kortti alkaa kuvapuoli alaspäin");
                maarat.merge(kortti.haeMerkki(), 1, Integer::sum);
            }
        }
        assertEquals(8, maarat.size());
        for (int pariIndeksi = 0; pariIndeksi < 8; pariIndeksi++) {
            String merkki = String.valueOf((char) ('A' + pariIndeksi));
            assertEquals(2, maarat.get(merkki), merkki);
        }
    }

    @Test
    void pariOnKaksiEriKorttia() {
        Lauta lauta = new Lauta(2, 2, new Random(1));
        Kortti ensimmainen = lauta.haeKortti(0, 1);
        Kortti toinen = lauta.haeKortti(1, 0);
        assertEquals("A", ensimmainen.haeMerkki());
        assertEquals("A", toinen.haeMerkki());
        assertNotSame(ensimmainen, toinen);
    }

    @Test
    void haeKorttiHylkaaLaudanUlkopuolisenPaikan() {
        Lauta lauta = new Lauta(2, 2, new Random(1));
        assertThrows(IllegalArgumentException.class, () -> lauta.haeKortti(-1, 0));
        assertThrows(IllegalArgumentException.class, () -> lauta.haeKortti(0, -1));
        assertThrows(IllegalArgumentException.class, () -> lauta.haeKortti(2, 0));
        assertThrows(IllegalArgumentException.class, () -> lauta.haeKortti(0, 2));
    }

    @Test
    void sekoitaHylkaaPuuttuvanListanTaiSatunnaisen() {
        assertThrows(IllegalArgumentException.class, () -> Lauta.sekoita(null, new Random(1)));
        assertThrows(IllegalArgumentException.class, () -> Lauta.sekoita(new ArrayList<>(), null));
    }

    @Test
    void sekoitaEiMuutaLyhytaListaa() {
        List<Kortti> tyhja = new ArrayList<>();
        Lauta.sekoita(tyhja, new Random(1));
        assertEquals(0, tyhja.size());

        List<Kortti> yksi = new ArrayList<>();
        yksi.add(new Kortti("A"));
        Lauta.sekoita(yksi, new Random(1));
        assertEquals(1, yksi.size());
        assertEquals("A", yksi.get(0).haeMerkki());
    }

    @Test
    void sekoitusSiemenella1VaihtaaErilaisetMerkit() {
        assertEquals(List.of("D", "A", "B", "C"), merkitSekoituksenJalkeen(1));
    }

    @Test
    void sekoitusSiemenella7VaihtaaErilaisetMerkit() {
        assertEquals(List.of("A", "B", "D", "C"), merkitSekoituksenJalkeen(7));
    }

    @Test
    void samaSiemenSekoittaaKaksiListaaSamoin() {
        assertEquals(merkitSekoituksenJalkeen(42), merkitSekoituksenJalkeen(42));
        assertEquals(List.of("D", "A", "B", "C"), merkitSekoituksenJalkeen(1));
    }

    @Test
    void siemen1AsettaaKaksiKertaaKaksiLaudanTunnettuunJarjestykseen() {
        Lauta lauta = new Lauta(2, 2, new Random(1));
        assertEquals(List.of("B", "A", "A", "B"), merkit(lauta));
    }

    @Test
    void siemen7AsettaaEsimerkkilaudanTunnettuunJarjestykseen() {
        Lauta lauta = new Lauta(4, 4, new Random(7));
        assertEquals(List.of(
                "B", "G", "A", "D",
                "B", "A", "D", "E",
                "C", "E", "G", "C",
                "F", "H", "H", "F"), merkit(lauta));
    }

    @Test
    void toinenSiemenAsettaaEriTunnetunLaudan() {
        Lauta lauta = new Lauta(4, 4, new Random(42));
        assertEquals(List.of(
                "H", "C", "A", "A",
                "D", "F", "H", "E",
                "B", "C", "E", "G",
                "G", "D", "B", "F"), merkit(lauta));
    }

    @Test
    void samaSiemenRakentaaSamanLaudanKahdesti() {
        assertEquals(merkit(new Lauta(4, 4, new Random(7))), merkit(new Lauta(4, 4, new Random(7))));
        assertEquals(merkit(new Lauta(6, 6, new Random(3))), merkit(new Lauta(6, 6, new Random(3))));
    }

    private static List<String> merkitSekoituksenJalkeen(long siemen) {
        List<Kortti> kortit = new ArrayList<>();
        kortit.add(new Kortti("A"));
        kortit.add(new Kortti("B"));
        kortit.add(new Kortti("C"));
        kortit.add(new Kortti("D"));
        Lauta.sekoita(kortit, new Random(siemen));
        List<String> merkit = new ArrayList<>();
        for (Kortti kortti : kortit) {
            merkit.add(kortti.haeMerkki());
        }
        return merkit;
    }

    private static List<String> merkit(Lauta lauta) {
        List<String> merkit = new ArrayList<>();
        for (int rivi = 0; rivi < lauta.haeRivit(); rivi++) {
            for (int sarake = 0; sarake < lauta.haeSarakkeet(); sarake++) {
                merkit.add(lauta.haeKortti(rivi, sarake).haeMerkki());
            }
        }
        return merkit;
    }
}
