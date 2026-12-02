package muistipeli;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

/**
 * Tarkistaa, että kaikki parit on jaettu laudalle ja että ne näkyvät
 * ruudukossa, kun jokainen pari on löydetty. Testi ei tarkista paikkoja.
 */
@Timeout(10)
public class ParitTesti {

    @Test
    void kaikkiParitOnJaettuJaNakyyKunNeOnLoydetty() {
        tarkistaKoko(new Lauta(2, 2));
        tarkistaKoko(new Lauta(4, 4));
    }

    private static void tarkistaKoko(Lauta lauta) {
        int ruutuja = lauta.haeRivit() * lauta.haeSarakkeet();
        Map<String, Integer> maarat = new HashMap<>();
        int laskettu = 0;
        for (int rivi = 0; rivi < lauta.haeRivit(); rivi++) {
            for (int sarake = 0; sarake < lauta.haeSarakkeet(); sarake++) {
                Kortti kortti = lauta.haeKortti(rivi, sarake);
                assertFalse(kortti.onkoKuvapuoliYlos());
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
        for (Integer maara : maarat.values()) {
            assertEquals(2, maara);
        }

        for (String merkki : maarat.keySet()) {
            int[][] sijainnit = etsi(lauta, merkki);
            lauta.kaannaYlos(sijainnit[0][0], sijainnit[0][1]);
            lauta.kaannaYlos(sijainnit[1][0], sijainnit[1][1]);
            assertTrue(lauta.onPari(), merkki);
            lauta.paataVuoro();
        }

        assertTrue(lauta.onPeliOhi());
        String ruudukko = lauta.piirra();
        assertFalse(ruudukko.contains(String.valueOf(Lauta.KUVAPUOLI_ALAS)));
        for (String merkki : maarat.keySet()) {
            assertEquals(2, laskeEsiintymat(ruudukko, merkki), merkki);
        }
    }

    private static int[][] etsi(Lauta lauta, String merkki) {
        int[][] loydetyt = new int[2][2];
        int osumia = 0;
        for (int rivi = 0; rivi < lauta.haeRivit(); rivi++) {
            for (int sarake = 0; sarake < lauta.haeSarakkeet(); sarake++) {
                if (merkki.equals(lauta.haeKortti(rivi, sarake).haeMerkki())) {
                    loydetyt[osumia][0] = rivi;
                    loydetyt[osumia][1] = sarake;
                    osumia++;
                }
            }
        }
        assertEquals(2, osumia, merkki);
        return loydetyt;
    }

    private static int laskeEsiintymat(String teksti, String merkki) {
        int maara = 0;
        int alku = 0;
        while ((alku = teksti.indexOf(merkki, alku)) >= 0) {
            maara++;
            alku += merkki.length();
        }
        return maara;
    }
}
