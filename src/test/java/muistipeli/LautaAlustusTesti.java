package muistipeli;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

/**
 * Arvioi osan 1: kortin ja parien arpomisen. Testiluokka hyväksytään vain,
 * jos sen kaikki testit menevät läpi.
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
    void konstruktoriHylkaaVaaratMitat() {
        assertThrows(IllegalArgumentException.class, () -> new Lauta(0, 4));
        assertThrows(IllegalArgumentException.class, () -> new Lauta(4, 0));
        assertThrows(IllegalArgumentException.class, () -> new Lauta(-1, 2));
        assertThrows(IllegalArgumentException.class, () -> new Lauta(2, -1));
        assertThrows(IllegalArgumentException.class, () -> new Lauta(10, 2));
        assertThrows(IllegalArgumentException.class, () -> new Lauta(2, 10));
        assertThrows(IllegalArgumentException.class, () -> new Lauta(3, 3));
        assertThrows(IllegalArgumentException.class, () -> new Lauta(1, 1));
        assertThrows(IllegalArgumentException.class, () -> new Lauta(9, 6));
    }

    @Test
    void uusiLautaOnKiinniJaJokainenMerkkiEsiintyyKahdesti() {
        Lauta lauta = new Lauta(4, 4);
        assertEquals(4, lauta.haeRivit());
        assertEquals(4, lauta.haeSarakkeet());
        assertEquals(0, lauta.haeVuorot());
        tarkistaParit(lauta);
    }

    @Test
    void arpaEiAsetaKorttejaAinaSamaanJarjestykseen() {
        Set<String> kulmat = new HashSet<>();
        List<String> ensimmainen = merkit(new Lauta(4, 4));
        boolean jokuEroaa = false;
        for (int kierros = 0; kierros < 40; kierros++) {
            Lauta lauta = new Lauta(4, 4);
            tarkistaParit(lauta);
            kulmat.add(lauta.haeKortti(0, 0).haeMerkki());
            if (!merkit(lauta).equals(ensimmainen)) {
                jokuEroaa = true;
            }
        }
        assertTrue(kulmat.size() > 1, "vasen yläkulma ei saa olla aina sama merkki");
        assertTrue(jokuEroaa, "arvotut laudat eivät saa olla kaikki samanlaisia");
    }

    @Test
    void valmisJarjestysAsettaaMerkitRiveittain() {
        Lauta lauta = TestiLaudat.pieni();
        assertEquals(List.of("B", "A", "A", "B"), merkit(lauta));
        Kortti ensimmainen = lauta.haeKortti(0, 1);
        Kortti toinen = lauta.haeKortti(1, 0);
        assertEquals("A", ensimmainen.haeMerkki());
        assertEquals("A", toinen.haeMerkki());
        assertNotSame(ensimmainen, toinen);
    }

    @Test
    void haeKorttiHylkaaLaudanUlkopuolisenPaikan() {
        Lauta lauta = TestiLaudat.pieni();
        assertThrows(IllegalArgumentException.class, () -> lauta.haeKortti(-1, 0));
        assertThrows(IllegalArgumentException.class, () -> lauta.haeKortti(0, -1));
        assertThrows(IllegalArgumentException.class, () -> lauta.haeKortti(2, 0));
        assertThrows(IllegalArgumentException.class, () -> lauta.haeKortti(0, 2));
    }

    private static void tarkistaParit(Lauta lauta) {
        int ruutuja = lauta.haeRivit() * lauta.haeSarakkeet();
        Map<String, Integer> maarat = new HashMap<>();
        int laskettu = 0;
        for (int rivi = 0; rivi < lauta.haeRivit(); rivi++) {
            for (int sarake = 0; sarake < lauta.haeSarakkeet(); sarake++) {
                Kortti kortti = lauta.haeKortti(rivi, sarake);
                assertFalse(kortti.onkoKuvapuoliYlos(), "kortti alkaa kuvapuoli alaspäin");
                maarat.merge(kortti.haeMerkki(), 1, Integer::sum);
                laskettu++;
            }
        }
        assertEquals(ruutuja, laskettu);
        assertEquals(ruutuja / 2, maarat.size());
        for (int pariIndeksi = 0; pariIndeksi < ruutuja / 2; pariIndeksi++) {
            String merkki = String.valueOf((char) ('A' + pariIndeksi));
            assertEquals(2, maarat.get(merkki), merkki);
        }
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
