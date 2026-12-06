package muistipeli;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PipedInputStream;
import java.io.PipedOutputStream;
import java.io.PrintStream;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.TimeUnit;

/**
 * Testien yhteiset apurit. Ei ole osa tehtävän lähtökoodia.
 */
public final class TestiApuri {

    private TestiApuri() {
    }

    static int[][] kentta(MuistipeliOhjelma peli, String nimi) {
        try {
            Field kentta = MuistipeliOhjelma.class.getDeclaredField(nimi);
            kentta.setAccessible(true);
            return (int[][]) kentta.get(peli);
        } catch (ReflectiveOperationException poikkeus) {
            throw new AssertionError(poikkeus);
        }
    }

    static int[][] kopioi(int[][] lauta) {
        int[][] kopio = new int[4][4];
        for (int rivi = 0; rivi < 4; rivi++) {
            System.arraycopy(lauta[rivi], 0, kopio[rivi], 0, 4);
        }
        return kopio;
    }

    static String koodi(int rivi, int sarake) {
        return Integer.toString((rivi + 1) * 10 + (sarake + 1));
    }

    static int[][] etsi(int[][] lauta, int arvo) {
        int[][] loydetyt = new int[2][2];
        int osumia = 0;
        for (int rivi = 0; rivi < 4; rivi++) {
            for (int sarake = 0; sarake < 4; sarake++) {
                if (lauta[rivi][sarake] == arvo) {
                    loydetyt[osumia][0] = rivi;
                    loydetyt[osumia][1] = sarake;
                    osumia++;
                }
            }
        }
        if (osumia != 2) {
            throw new AssertionError("Arvoa " + arvo + " pitää olla laudalla tasan kahdesti, löytyi " + osumia);
        }
        return loydetyt;
    }

    static int[] eriArvo(int[][] lauta, int rivi, int sarake) {
        int arvo = lauta[rivi][sarake];
        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 4; c++) {
                if ((r != rivi || c != sarake) && lauta[r][c] != arvo && lauta[r][c] != 0) {
                    return new int[] { r, c };
                }
            }
        }
        throw new AssertionError("Laudalta ei löytynyt toista numeroa");
    }

    /**
     * Ruudukko, jonka testit odottavat näkevänsä. Rivien ja sarakkeiden numerot
     * ovat 1–4. Kiinni oleva ruutu on {@code #}.
     */
    static String ruudukko(int[][] lauta, boolean[][] auki) {
        StringBuilder rakentaja = new StringBuilder();
        rakentaja.append("  1 2 3 4\n");
        for (int rivi = 0; rivi < 4; rivi++) {
            rakentaja.append(rivi + 1);
            for (int sarake = 0; sarake < 4; sarake++) {
                rakentaja.append(' ');
                if (auki != null && auki[rivi][sarake]) {
                    rakentaja.append(lauta[rivi][sarake]);
                } else {
                    rakentaja.append('#');
                }
            }
            rakentaja.append('\n');
        }
        return rakentaja.toString();
    }

    static boolean[][] vain(int[]... paikat) {
        boolean[][] auki = new boolean[4][4];
        for (int[] paikka : paikat) {
            auki[paikka[0]][paikka[1]] = true;
        }
        return auki;
    }

    static void edella(String tuloste, String edeltava, String viesti) {
        int kohta = tuloste.indexOf(viesti);
        assertTrue(kohta >= 0, "Tulosteesta puuttuu: " + viesti + "\n" + tuloste);
        String ennen = tuloste.substring(0, kohta).stripTrailing();
        assertTrue(ennen.endsWith(edeltava.stripTrailing()),
                "Ennen tekstiä \"" + viesti + "\" odotettiin ruudukkoa\n" + edeltava + "\nmutta tuloste oli\n" + tuloste);
    }

    /**
     * Ajaa {@link MuistipeliOhjelma#aja()} omassa säikeessä ja syöttää sille rivejä.
     * Palauttaa {@code System.in}- ja {@code System.out}-virrat entiselleen.
     */
    static final class PeliAjo implements AutoCloseable {

        private final ByteArrayOutputStream muisti = new ByteArrayOutputStream();
        private final PipedOutputStream syoteUlos;
        private final PrintStream tuloste;
        private final InputStream vanhaSisaan;
        private final PrintStream vanhaUlos;
        private final MuistipeliOhjelma peli = new MuistipeliOhjelma();
        private final Thread saie;
        private volatile Throwable virhe;
        private boolean syoteSuljettu;

        PeliAjo() throws IOException {
            vanhaSisaan = System.in;
            vanhaUlos = System.out;
            syoteUlos = new PipedOutputStream();
            PipedInputStream syoteSisaan = new PipedInputStream(syoteUlos, 16 * 1024);
            tuloste = new PrintStream(muisti, true, StandardCharsets.UTF_8);
            System.setIn(syoteSisaan);
            System.setOut(tuloste);
            saie = new Thread(() -> {
                try {
                    peli.aja();
                } catch (Throwable poikkeus) {
                    virhe = poikkeus;
                }
            }, "muistipeli-aja");
            saie.setDaemon(true);
            saie.start();
        }

        MuistipeliOhjelma peli() {
            return peli;
        }

        String tuloste() {
            tuloste.flush();
            return muisti.toString(StandardCharsets.UTF_8);
        }

        void odota(String osa) throws InterruptedException {
            long takaraja = System.nanoTime() + TimeUnit.SECONDS.toNanos(15);
            while (System.nanoTime() < takaraja) {
                String nyt = tuloste();
                if (nyt.contains(osa)) {
                    return;
                }
                if (virhe != null) {
                    throw new AssertionError("aja() heitti poikkeuksen ennen tekstiä: " + osa + "\n" + nyt, virhe);
                }
                if (!saie.isAlive()) {
                    throw new AssertionError("Ohjelma päättyi ennen tekstiä: " + osa + "\n" + nyt);
                }
                Thread.sleep(10);
            }
            throw new AssertionError("Aikakatkaisu, tulosteesta puuttuu: " + osa + "\n" + tuloste());
        }

        void kirjoita(String rivi) throws IOException {
            syoteUlos.write((rivi + "\n").getBytes(StandardCharsets.UTF_8));
            syoteUlos.flush();
        }

        void suljeSyote() throws IOException {
            if (!syoteSuljettu) {
                syoteSuljettu = true;
                syoteUlos.close();
            }
        }

        void odotaPaattyy() throws InterruptedException {
            saie.join(15_000);
            if (saie.isAlive()) {
                throw new AssertionError("aja() ei päättynyt\n" + tuloste());
            }
            if (virhe != null) {
                throw new AssertionError("aja() heitti poikkeuksen", virhe);
            }
        }

        @Override
        public void close() throws IOException, InterruptedException {
            suljeSyote();
            saie.join(5_000);
            if (saie.isAlive()) {
                saie.interrupt();
                saie.join(1_000);
            }
            System.setIn(vanhaSisaan);
            System.setOut(vanhaUlos);
        }
    }
}
