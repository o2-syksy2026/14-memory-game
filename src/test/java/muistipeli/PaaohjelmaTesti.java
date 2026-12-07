package muistipeli;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

/**
 * Tarkistaa pääohjelman vuoron: paljastusruudukko tulostetaan ennen taukoa,
 * tauko on 1000 ms mutta testi ei nuku, ja hutin jälkeen ruudukko tulostetaan
 * uudelleen sellaisena kuin se oli ennen vuoroa.
 */
@Timeout(10)
public class PaaohjelmaTesti {

    private static final String PIILO_2X2 = ""
            + "  1 2\n"
            + "1 # #\n"
            + "2 # #\n";

    private static final String HUTI_PALJASTUS = ""
            + "  1 2\n"
            + "1 B A\n"
            + "2 # #\n";

    private static final String PARI_PALJASTUS = ""
            + "  1 2\n"
            + "1 # A\n"
            + "2 A #\n";

    @Test
    void taukoOnSekuntiEikaTestiNukuSita() {
        assertEquals(1000L, Paaohjelma.TAUKO_MILLISEKUNNIT);
        List<Long> odotukset = new ArrayList<>();
        pelaa("1 1\n1 2\n", TestiLaudat.pieni(), odotukset);
        assertEquals(List.of(Paaohjelma.TAUKO_MILLISEKUNNIT), odotukset);
    }

    @Test
    void hutiTulostaaPaljastuksenJaTauonJalkeenAlkuperaisenRuudukon() throws Exception {
        List<String> ennenTaukoa = new ArrayList<>();
        String kaikki = pelaa("1 1\n1 2\n", TestiLaudat.pieni(), new ArrayList<>(), ennenTaukoa);

        assertEquals(1, ennenTaukoa.size());
        assertTrue(ennenTaukoa.get(0).endsWith(HUTI_PALJASTUS), ennenTaukoa.get(0));
        assertFalse(ennenTaukoa.get(0).contains("Ei paria"));

        String jalkeen = kaikki.substring(ennenTaukoa.get(0).length());
        assertTrue(jalkeen.contains(PIILO_2X2), jalkeen);
        assertTrue(jalkeen.contains("Ei paria, kortit kääntyvät takaisin."), jalkeen);
        int paljastusKohta = kaikki.indexOf(HUTI_PALJASTUS);
        assertTrue(paljastusKohta >= 0);
        assertTrue(kaikki.indexOf(PIILO_2X2, paljastusKohta + HUTI_PALJASTUS.length()) > paljastusKohta);
    }

    @Test
    void pariPysyyTulosteessaTauonJalkeen() throws Exception {
        List<String> ennenTaukoa = new ArrayList<>();
        String kaikki = pelaa("1 2\n2 1\n", TestiLaudat.pieni(), new ArrayList<>(), ennenTaukoa);

        assertEquals(1, ennenTaukoa.size());
        assertTrue(ennenTaukoa.get(0).endsWith(PARI_PALJASTUS), ennenTaukoa.get(0));
        String jalkeen = kaikki.substring(ennenTaukoa.get(0).length());
        assertTrue(jalkeen.contains(PARI_PALJASTUS), jalkeen);
        assertTrue(jalkeen.contains("Pari löytyi!"), jalkeen);
        assertFalse(jalkeen.contains(PIILO_2X2), jalkeen);
    }

    @Test
    void riviJaSarakeVoidaanAntaaIlmanValilyontia() throws Exception {
        List<String> ennenTaukoa = new ArrayList<>();
        String kaikki = pelaa("12\n21\n", TestiLaudat.pieni(), new ArrayList<>(), ennenTaukoa);

        assertEquals(1, ennenTaukoa.size());
        assertTrue(ennenTaukoa.get(0).endsWith(PARI_PALJASTUS), ennenTaukoa.get(0));
        assertTrue(kaikki.contains("Pari löytyi!"), kaikki);
    }

    @Test
    void hutiPalauttaaRuudukonTauonJalkeenSellaiseksiKuinSeOli() throws Exception {
        String pariRuudukko = ""
                + "  1 2 3 4\n"
                + "1 # # A #\n"
                + "2 # A # #\n"
                + "3 # # # #\n"
                + "4 # # # #\n";
        String hutiPaljastus = ""
                + "  1 2 3 4\n"
                + "1 B G A #\n"
                + "2 # A # #\n"
                + "3 # # # #\n"
                + "4 # # # #\n";
        List<String> ennenTaukoa = new ArrayList<>();
        String kaikki = pelaa(
                "1 3\n2 2\n1 1\n1 2\n",
                TestiLaudat.esimerkki(),
                new ArrayList<>(),
                ennenTaukoa);

        assertEquals(2, ennenTaukoa.size());
        assertEquals(1000L, Paaohjelma.TAUKO_MILLISEKUNNIT);
        assertTrue(ennenTaukoa.get(1).endsWith(hutiPaljastus), ennenTaukoa.get(1));
        String jalkeen = kaikki.substring(ennenTaukoa.get(1).length());
        assertTrue(jalkeen.startsWith(pariRuudukko), jalkeen);
        assertTrue(jalkeen.contains("Ei paria, kortit kääntyvät takaisin."));
    }

    private static String pelaa(String syote, Lauta lauta, List<Long> odotukset) {
        try {
            return pelaa(syote, lauta, odotukset, new ArrayList<>());
        } catch (Exception poikkeus) {
            throw new AssertionError(poikkeus);
        }
    }

    private static String pelaa(String syote, Lauta lauta, List<Long> odotukset, List<String> ennenTaukoa)
            throws Exception {
        ByteArrayOutputStream muisti = new ByteArrayOutputStream();
        PrintStream tuloste = new PrintStream(muisti, true, StandardCharsets.UTF_8);
        Tauko tauko = millisekunnit -> {
            odotukset.add(millisekunnit);
            ennenTaukoa.add(muisti.toString(StandardCharsets.UTF_8));
        };
        Paaohjelma.pelaa(new Scanner(syote), tuloste, lauta, tauko);
        return muisti.toString(StandardCharsets.UTF_8);
    }
}
