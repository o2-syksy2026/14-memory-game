package muistipeli;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.api.parallel.ResourceAccessMode;
import org.junit.jupiter.api.parallel.ResourceLock;
import org.junit.jupiter.api.parallel.Resources;

/**
 * Osa 3. Koko peli: ohje, syötteen loppuminen ja kaikkien kahdeksan parin löytyminen.
 */
@Timeout(30)
@ResourceLock(value = Resources.SYSTEM_OUT, mode = ResourceAccessMode.READ_WRITE)
@ResourceLock(value = "java.lang.System.in", mode = ResourceAccessMode.READ_WRITE)
public class PeliTesti {

    private static final String OHJE_11 =
            "11 on vasen yläkulma, 22 on rivi 2 ja sarake 2, 44 on oikea alakulma.";

    @Test
    void ohjeKertooKaksiNumeroa() throws Exception {
        try (TestiApuri.PeliAjo ajo = new TestiApuri.PeliAjo()) {
            String piilo = TestiApuri.ruudukko(new int[4][4], null);
            ajo.odota(piilo);
            String tuloste = ajo.tuloste();
            assertTrue(tuloste.contains("Muistipeli"), tuloste);
            assertTrue(tuloste.contains("Käännä vuorossa kaksi korttia. Pari jää auki, huti kääntyy kiinni."), tuloste);
            assertTrue(tuloste.contains(OHJE_11), tuloste);
            assertTrue(tuloste.indexOf(OHJE_11) < tuloste.indexOf(piilo), tuloste);
        }
    }

    @Test
    void syoteLoppuiPaattaaOhjelman() throws Exception {
        try (TestiApuri.PeliAjo ajo = new TestiApuri.PeliAjo()) {
            ajo.odota(TestiApuri.ruudukko(new int[4][4], null));
            ajo.suljeSyote();
            ajo.odota("Syöte loppui.");
            ajo.odotaPaattyy();
        }
    }

    @Test
    void kaikkiParitKahdeksallaVuorolla() throws Exception {
        try (TestiApuri.PeliAjo ajo = new TestiApuri.PeliAjo()) {
            int[][] lauta = odotaJaKopioi(ajo);
            pelaaKaikkiParit(ajo, lauta, 0);
            ajo.odota("Kaikki parit löytyivät 8 vuorolla.");
            ajo.odotaPaattyy();

            String tuloste = ajo.tuloste();
            TestiApuri.edella(tuloste, TestiApuri.ruudukko(lauta, kaikkiAuki()), "Kaikki parit löytyivät 8 vuorolla.");
            assertFalse(tuloste.contains("Kaikki parit löytyivät 9"), tuloste);
        }
    }

    @Test
    void hutiKasvattaaVuoromaaraa() throws Exception {
        try (TestiApuri.PeliAjo ajo = new TestiApuri.PeliAjo()) {
            int[][] lauta = odotaJaKopioi(ajo);
            int[] toinen = TestiApuri.eriArvo(lauta, 0, 0);
            ajo.kirjoita("11");
            ajo.kirjoita(TestiApuri.koodi(toinen[0], toinen[1]));
            ajo.odota("Vuoroja: 1\n");
            ajo.odota("Ei paria, kortit kääntyvät takaisin.");

            pelaaKaikkiParit(ajo, lauta, 1);
            ajo.odota("Kaikki parit löytyivät 9 vuorolla.");
            ajo.odotaPaattyy();
        }
    }

    private static int[][] odotaJaKopioi(TestiApuri.PeliAjo ajo) throws Exception {
        ajo.odota(TestiApuri.ruudukko(new int[4][4], null));
        return TestiApuri.kopioi(TestiApuri.kentta(ajo.peli(), "korttipoyta"));
    }

    private static void pelaaKaikkiParit(TestiApuri.PeliAjo ajo, int[][] lauta, int vuorojaEnnen) throws Exception {
        for (int pari = 1; pari <= 8; pari++) {
            int[][] paikat = TestiApuri.etsi(lauta, pari);
            ajo.kirjoita(TestiApuri.koodi(paikat[0][0], paikat[0][1]));
            ajo.kirjoita(TestiApuri.koodi(paikat[1][0], paikat[1][1]));
            ajo.odota("Vuoroja: " + (vuorojaEnnen + pari) + "\n");
        }
    }

    private static boolean[][] kaikkiAuki() {
        boolean[][] auki = new boolean[4][4];
        for (int rivi = 0; rivi < 4; rivi++) {
            for (int sarake = 0; sarake < 4; sarake++) {
                auki[rivi][sarake] = true;
            }
        }
        return auki;
    }
}
