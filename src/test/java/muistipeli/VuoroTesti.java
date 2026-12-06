package muistipeli;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;
import org.junit.jupiter.api.parallel.ResourceAccessMode;
import org.junit.jupiter.api.parallel.ResourceLock;
import org.junit.jupiter.api.parallel.Resources;

/**
 * Osa 2. Yksi vuoro: kahden numeron paikka, paljastus, yhden millisekunnin
 * tauon jälkeen joko auki jäävä pari tai entiselleen palautuva huti.
 */
@Timeout(30)
@ResourceLock(value = Resources.SYSTEM_OUT, mode = ResourceAccessMode.READ_WRITE)
@ResourceLock(value = "java.lang.System.in", mode = ResourceAccessMode.READ_WRITE)
public class VuoroTesti {

    @Test
    void syote11KaantaaVasenYlakulman() throws Exception {
        assertKaantaa(0, 0, "11");
    }

    @Test
    void syote22KaantaaRivin2Sarakkeen2() throws Exception {
        assertKaantaa(1, 1, "22");
    }

    @Test
    void syote12KaantaaRivin1Sarakkeen2() throws Exception {
        assertKaantaa(0, 1, "12");
    }

    @Test
    void syote44KaantaaOikeanAlakulman() throws Exception {
        assertKaantaa(3, 3, "44");
    }

    @Test
    void virheellinenSyoteEiKulutaVuoroa() throws Exception {
        try (TestiApuri.PeliAjo ajo = new TestiApuri.PeliAjo()) {
            ajo.odota(TestiApuri.ruudukko(new int[4][4], null));
            int[][] lauta = TestiApuri.kopioi(TestiApuri.kentta(ajo.peli(), "korttipoyta"));
            String piilo = TestiApuri.ruudukko(lauta, null);

            ajo.kirjoita("99");
            ajo.kirjoita("10");
            ajo.kirjoita("1 1");
            ajo.kirjoita("ab");
            ajo.kirjoita("11");
            String paljastus = TestiApuri.ruudukko(lauta, TestiApuri.vain(new int[] { 0, 0 }));
            ajo.odota(paljastus);

            String tuloste = ajo.tuloste();
            assertTrue(laske(tuloste, "Anna kaksi numeroa väliltä 1–4, esimerkiksi 23.") >= 4, tuloste);
            assertFalse(tuloste.contains("Vuoroja:"), tuloste);
            assertTrue(tuloste.contains(piilo), tuloste);
            assertTrue(tuloste.indexOf(paljastus) > tuloste.indexOf(piilo), tuloste);
        }
    }

    @Test
    void hutiTulostaaPaljastuksenJaPalauttaaVanhanRuudukon() throws Exception {
        try (TestiApuri.PeliAjo ajo = new TestiApuri.PeliAjo()) {
            int[][] lauta = odotaLauta(ajo);
            String piilo = TestiApuri.ruudukko(lauta, null);
            int[] toinen = TestiApuri.eriArvo(lauta, 0, 0);

            ajo.kirjoita("11");
            ajo.kirjoita(TestiApuri.koodi(toinen[0], toinen[1]));
            ajo.odota("Ei paria, kortit kääntyvät takaisin.");
            ajo.odota("Vuoroja: 1\n");

            String paljastus = TestiApuri.ruudukko(lauta, TestiApuri.vain(new int[] { 0, 0 }, toinen));
            String tuloste = ajo.tuloste();
            int paljastusKohta = tuloste.indexOf(paljastus);
            int viestiKohta = tuloste.indexOf("Ei paria, kortit kääntyvät takaisin.");
            assertTrue(paljastusKohta >= 0, tuloste);
            assertTrue(viestiKohta > paljastusKohta, tuloste);
            TestiApuri.edella(tuloste, piilo, "Ei paria, kortit kääntyvät takaisin.");
            assertFalse(tuloste.contains("Pari löytyi!"), tuloste);
        }
    }

    @Test
    void pariJaaKortitAuki() throws Exception {
        try (TestiApuri.PeliAjo ajo = new TestiApuri.PeliAjo()) {
            int[][] lauta = odotaLauta(ajo);
            int[][] paikat = TestiApuri.etsi(lauta, lauta[0][0]);
            String pariRuudukko = TestiApuri.ruudukko(lauta, TestiApuri.vain(paikat[0], paikat[1]));

            ajo.kirjoita(TestiApuri.koodi(paikat[0][0], paikat[0][1]));
            ajo.kirjoita(TestiApuri.koodi(paikat[1][0], paikat[1][1]));
            ajo.odota("Pari löytyi!");
            ajo.odota("Vuoroja: 1\n");

            String tuloste = ajo.tuloste();
            TestiApuri.edella(tuloste, pariRuudukko, "Pari löytyi!");
            assertFalse(tuloste.contains("Ei paria"), tuloste);
        }
    }

    @Test
    void samaaKorttiaEiVoiKaantaaKahdestiSamassaVuorossa() throws Exception {
        try (TestiApuri.PeliAjo ajo = new TestiApuri.PeliAjo()) {
            int[][] lauta = odotaLauta(ajo);
            int[][] paikat = TestiApuri.etsi(lauta, lauta[1][1]);
            String pariRuudukko = TestiApuri.ruudukko(lauta, TestiApuri.vain(paikat[0], paikat[1]));

            ajo.kirjoita(TestiApuri.koodi(paikat[0][0], paikat[0][1]));
            ajo.kirjoita(TestiApuri.koodi(paikat[0][0], paikat[0][1]));
            ajo.odota("Kortti on jo auki.");
            ajo.kirjoita(TestiApuri.koodi(paikat[1][0], paikat[1][1]));
            ajo.odota("Pari löytyi!");
            ajo.odota("Vuoroja: 1\n");

            String tuloste = ajo.tuloste();
            TestiApuri.edella(tuloste, pariRuudukko, "Pari löytyi!");
            assertFalse(tuloste.contains("Vuoroja: 2"), tuloste);
        }
    }

    @Test
    void loydettyPariPysyyAukiJaHutiPalauttaaSen() throws Exception {
        try (TestiApuri.PeliAjo ajo = new TestiApuri.PeliAjo()) {
            int[][] lauta = odotaLauta(ajo);
            int[][] pari = TestiApuri.etsi(lauta, lauta[0][0]);
            boolean[][] auki = TestiApuri.vain(pari[0], pari[1]);
            String pariRuudukko = TestiApuri.ruudukko(lauta, auki);

            ajo.kirjoita(TestiApuri.koodi(pari[0][0], pari[0][1]));
            ajo.kirjoita(TestiApuri.koodi(pari[1][0], pari[1][1]));
            ajo.odota("Vuoroja: 1\n");

            int[] eka = ensimmainenKiinni(lauta, auki);
            int[] toka = eriKiinni(lauta, auki, eka);
            boolean[][] paljastusAuki = TestiApuri.vain(pari[0], pari[1], eka, toka);

            ajo.kirjoita(TestiApuri.koodi(eka[0], eka[1]));
            ajo.kirjoita(TestiApuri.koodi(pari[0][0], pari[0][1]));
            ajo.odota("Kortti on jo auki.");
            ajo.kirjoita(TestiApuri.koodi(toka[0], toka[1]));
            ajo.odota("Ei paria, kortit kääntyvät takaisin.");
            ajo.odota("Vuoroja: 2\n");

            String paljastus = TestiApuri.ruudukko(lauta, paljastusAuki);
            String tuloste = ajo.tuloste();
            int paljastusKohta = tuloste.indexOf(paljastus);
            int viestiKohta = tuloste.indexOf("Ei paria, kortit kääntyvät takaisin.");
            assertTrue(paljastusKohta >= 0, tuloste);
            assertTrue(viestiKohta > paljastusKohta, tuloste);
            TestiApuri.edella(tuloste, pariRuudukko, "Ei paria, kortit kääntyvät takaisin.");
        }
    }

    private static void assertKaantaa(int rivi, int sarake, String syote) throws Exception {
        try (TestiApuri.PeliAjo ajo = new TestiApuri.PeliAjo()) {
            int[][] lauta = odotaLauta(ajo);
            ajo.kirjoita(syote);
            String paljastus = TestiApuri.ruudukko(lauta, TestiApuri.vain(new int[] { rivi, sarake }));
            ajo.odota(paljastus);
            assertTrue(ajo.tuloste().contains("Ensimmäinen kortti: "), ajo.tuloste());
        }
    }

    private static int[][] odotaLauta(TestiApuri.PeliAjo ajo) throws Exception {
        ajo.odota(TestiApuri.ruudukko(new int[4][4], null));
        return TestiApuri.kopioi(TestiApuri.kentta(ajo.peli(), "korttipoyta"));
    }

    private static int[] ensimmainenKiinni(int[][] lauta, boolean[][] auki) {
        for (int rivi = 0; rivi < 4; rivi++) {
            for (int sarake = 0; sarake < 4; sarake++) {
                if (!auki[rivi][sarake]) {
                    return new int[] { rivi, sarake };
                }
            }
        }
        throw new AssertionError("Kaikki ruudut olivat auki");
    }

    private static int laske(String teksti, String osa) {
        int maara = 0;
        int kohta = 0;
        while ((kohta = teksti.indexOf(osa, kohta)) >= 0) {
            maara++;
            kohta += osa.length();
        }
        return maara;
    }

    private static int[] eriKiinni(int[][] lauta, boolean[][] auki, int[] eka) {
        for (int rivi = 0; rivi < 4; rivi++) {
            for (int sarake = 0; sarake < 4; sarake++) {
                if (!auki[rivi][sarake] && (rivi != eka[0] || sarake != eka[1])
                        && lauta[rivi][sarake] != lauta[eka[0]][eka[1]]) {
                    return new int[] { rivi, sarake };
                }
            }
        }
        throw new AssertionError("Toista kiinni olevaa korttia ei löytynyt");
    }
}
