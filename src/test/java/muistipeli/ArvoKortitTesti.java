package muistipeli;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

/**
 * Osa 1. Kortit arvotaan koko 4×4-laudalle, ja {@code parienMaara} rajaa
 * parien määrän. {@code onVapaaPaikka} on valmis metodi: ruutu on vapaa vain
 * kun siinä ei ole numeroa ja paikkaa ei ole varattu.
 */
@Timeout(10)
public class ArvoKortitTesti {

    @Test
    void tyhjaLautaEiOleVapaaEnnenArpomista() {
        MuistipeliOhjelma peli = new MuistipeliOhjelma();
        assertFalse(peli.onVapaaPaikka(0, 0));
        assertFalse(peli.onVapaaPaikka(3, 3));
    }

    @Test
    void vapaaPaikkaTunnistaaNollanJaMiinusYhden() {
        MuistipeliOhjelma peli = new MuistipeliOhjelma();
        int[][] kortit = TestiApuri.kentta(peli, "korttipoyta");
        int[][] varatut = TestiApuri.kentta(peli, "varatutpaikat");

        kortit[2][1] = 0;
        varatut[2][1] = -1;
        assertTrue(peli.onVapaaPaikka(2, 1));

        kortit[2][1] = 4;
        varatut[2][1] = -1;
        assertFalse(peli.onVapaaPaikka(2, 1));

        kortit[2][1] = 0;
        varatut[2][1] = -2;
        assertFalse(peli.onVapaaPaikka(2, 1));
    }

    @Test
    void kahdeksanPariaTayttaaKokoLaudan() {
        MuistipeliOhjelma peli = new MuistipeliOhjelma();
        peli.arvoKortit(8);
        tarkistaParit(peli, 8);
    }

    @Test
    void parienMaaraRajaaMontakoPariaArvotaan() {
        MuistipeliOhjelma kolme = new MuistipeliOhjelma();
        kolme.arvoKortit(3);
        tarkistaParit(kolme, 3);

        MuistipeliOhjelma yksi = new MuistipeliOhjelma();
        yksi.arvoKortit(1);
        tarkistaParit(yksi, 1);
    }

    @Test
    void uusiArvontaTyhjentaaVanhatKortit() {
        MuistipeliOhjelma peli = new MuistipeliOhjelma();
        peli.arvoKortit(8);
        peli.arvoKortit(1);
        tarkistaParit(peli, 1);
    }

    @Test
    void laudatEivatOleAinaSamat() {
        Set<String> laudat = new HashSet<>();
        for (int i = 0; i < 20; i++) {
            MuistipeliOhjelma peli = new MuistipeliOhjelma();
            peli.arvoKortit(8);
            laudat.add(Arrays.deepToString(TestiApuri.kentta(peli, "korttipoyta")));
        }
        assertTrue(laudat.size() > 1, "Kahdenkymmenen pelin laudat olivat kaikki samanlaiset");
    }

    private static void tarkistaParit(MuistipeliOhjelma peli, int parienMaara) {
        int[][] kortit = TestiApuri.kentta(peli, "korttipoyta");
        int[][] varatut = TestiApuri.kentta(peli, "varatutpaikat");
        assertEquals(4, kortit.length, "korttipoyta");
        assertEquals(4, varatut.length, "varatutpaikat");

        Map<Integer, Integer> maarat = new HashMap<>();
        int taydettyja = 0;
        for (int rivi = 0; rivi < 4; rivi++) {
            assertEquals(4, kortit[rivi].length);
            assertEquals(4, varatut[rivi].length);
            for (int sarake = 0; sarake < 4; sarake++) {
                int arvo = kortit[rivi][sarake];
                if (arvo == 0) {
                    assertEquals(-1, varatut[rivi][sarake], "vapaa ruutu (" + rivi + ", " + sarake + ")");
                    assertTrue(peli.onVapaaPaikka(rivi, sarake));
                } else {
                    assertTrue(arvo >= 1 && arvo <= parienMaara,
                            "ruudussa (" + rivi + ", " + sarake + ") oli " + arvo);
                    assertEquals(-2, varatut[rivi][sarake], "varattu ruutu (" + rivi + ", " + sarake + ")");
                    assertFalse(peli.onVapaaPaikka(rivi, sarake));
                    maarat.merge(arvo, 1, Integer::sum);
                    taydettyja++;
                }
            }
        }

        assertEquals(parienMaara * 2, taydettyja);
        assertEquals(parienMaara, maarat.size());
        for (int pari = 1; pari <= parienMaara; pari++) {
            assertEquals(2, maarat.get(pari), "pari " + pari);
        }

        if (parienMaara == 8) {
            assertTrue(kortit[0][0] != 0 && kortit[0][3] != 0 && kortit[3][0] != 0 && kortit[3][3] != 0,
                    "Jokaisen indeksin 0, 1, 2 ja 3 pitää tulla käyttöön. "
                            + "random.nextInt(4) palauttaa ne. nextInt(1, 4) ei palauta nollaa, "
                            + "joten ensimmäinen rivi ja ensimmäinen sarake jäisivät tyhjiksi.");
        }
    }
}
