package muistipeli;

import java.io.PrintStream;
import java.util.Scanner;

/**
 * Kysyy siirrot, tulostaa laudan ja odottaa sekunnin, jotta pelaaja ehtii
 * painaa mieleen käännetyt merkit. Pelin säännöt ovat luokassa {@link Lauta}.
 *
 * <p>
 * Lauta arvotaan joka ajolla uudelleen. Ohjelma ei käytä siementä.
 */
public class Paaohjelma {

    /**
     * Kuinka kauan käännetyt kortit näkyvät ennen vuoron ratkaisua.
     * Oikea peli nukkuu aina tämän ajan.
     */
    public static final long TAUKO_MILLISEKUNNIT = 1000;

    /**
     * Käynnistää 4×4-muistipelin. Tauko on {@link #nuku}, eli ohjelma kutsuu
     * {@link Thread#sleep(long)} arvolla {@link #TAUKO_MILLISEKUNNIT}.
     *
     * @param argumentit ei käytössä
     * @throws InterruptedException jos sekunnin odotus keskeytetään
     */
    public static void main(String[] argumentit) throws InterruptedException {
        pelaa(new Scanner(System.in), System.out, new Lauta(4, 4), Paaohjelma::nuku);
    }

    /**
     * Oikean pelin tauko. Kutsuu {@link Thread#sleep(long)}.
     *
     * @param millisekunnit odotuksen pituus, pelissä {@link #TAUKO_MILLISEKUNNIT}
     * @throws InterruptedException jos uni keskeytetään
     */
    public static void nuku(long millisekunnit) throws InterruptedException {
        Thread.sleep(millisekunnit);
    }

    /**
     * Pelaa yhden pelin. Metodi päättyy, kun kaikki parit on löydetty tai syöte loppuu.
     *
     * <p>
     * Kun vuoron molemmat kortit on käännetty, ruudukko tulostetaan merkit
     * näkyvissä. Sitten kutsutaan {@code tauko.odota(TAUKO_MILLISEKUNNIT)}.
     * Parin kortit jäävät auki. Hutin jälkeen kortit käännetään kiinni ja
     * ruudukko tulostetaan uudelleen sellaisena kuin se oli ennen vuoroa.
     *
     * @param lukija rivit, joista siirrot luetaan
     * @param tuloste tuloste
     * @param lauta pelattava lauta
     * @param tauko odotus ennen vuoron ratkaisua; oikea peli antaa {@link #nuku}
     * @throws InterruptedException jos tauko keskeytetään
     */
    static void pelaa(Scanner lukija, PrintStream tuloste, Lauta lauta, Tauko tauko)
            throws InterruptedException {
        tuloste.println("Muistipeli");
        tuloste.println("Laudalla on pareittain samoja kirjaimia. Käännä vuorossa kaksi korttia.");
        tuloste.println("Käännetyt merkit jäävät näkyviin sekunniksi. Pari jää auki, huti kääntyy kiinni.");
        tuloste.println("Anna rivi ja sarake peräkkäin, esimerkiksi 12 (myös 1 2 käy).");
        tuloste.println();
        while (!lauta.onPeliOhi()) {
            tuloste.print(lauta.piirra());
            tuloste.println();
            if (!kaannaSeuraava(lukija, tuloste, lauta, "Ensimmäinen kortti (rivi sarake): ")) {
                return;
            }
            tuloste.print(lauta.piirra());
            tuloste.println();
            if (!kaannaSeuraava(lukija, tuloste, lauta, "Toinen kortti (rivi sarake): ")) {
                return;
            }
            tuloste.print(lauta.piirra());
            tuloste.flush();
            tauko.odota(TAUKO_MILLISEKUNNIT);
            boolean pari = lauta.onPari();
            lauta.paataVuoro();
            tuloste.print(lauta.piirra());
            if (pari) {
                tuloste.println("Pari löytyi!");
            } else {
                tuloste.println("Ei paria, kortit kääntyvät takaisin.");
            }
            tuloste.println("Vuoroja: " + lauta.haeVuorot());
            tuloste.println();
        }
        tuloste.print(lauta.piirra());
        tuloste.println("Kaikki parit löytyivät " + lauta.haeVuorot() + " vuorolla.");
    }

    /**
     * Kysyy yhden kelvollisen kortin. Virheellinen rivi kysytään uudestaan.
     *
     * @param lukija rivit, joista siirto luetaan
     * @param tuloste tuloste
     * @param lauta pelattava lauta
     * @param kehote kysymys pelaajalle
     * @return {@code false} jos syöte loppui
     */
    private static boolean kaannaSeuraava(Scanner lukija, PrintStream tuloste, Lauta lauta, String kehote) {
        while (true) {
            tuloste.print(kehote);
            if (!lukija.hasNextLine()) {
                tuloste.println();
                tuloste.println("Syöte loppui.");
                return false;
            }
            String riviSyote = lukija.nextLine().trim();
            if (riviSyote.isEmpty()) {
                tuloste.println("Anna rivi ja sarake, esimerkiksi 12.");
                continue;
            }
            String[] osat = erotteleRiviJaSarake(riviSyote);
            if (osat.length != 2) {
                tuloste.println("Anna rivi ja sarake, esimerkiksi 12.");
                continue;
            }
            try {
                // Pelaaja numeroi rivit ja sarakkeet ykkösestä, lauta nollasta.
                int rivi = Integer.parseInt(osat[0]) - 1;
                int sarake = Integer.parseInt(osat[1]) - 1;
                lauta.kaannaYlos(rivi, sarake);
                return true;
            } catch (NumberFormatException poikkeus) {
                tuloste.println("Anna rivi ja sarake kokonaislukuina.");
            } catch (IllegalArgumentException | IllegalStateException poikkeus) {
                String viesti = poikkeus.getMessage();
                tuloste.println(viesti == null || viesti.isBlank() ? "Siirto ei kelpaa." : viesti);
            }
        }
    }

    /**
     * Erottelee syötteestä rivin ja sarakkeen. Välilyöntiä ei tarvita:
     * {@code "12"} tarkoittaa riviä 1 ja saraketta 2. Myös {@code "1 2"} kelpaa.
     *
     * @param riviSyote pelaajan syöte ilman alku- ja loppuvälilyöntejä
     * @return osat; jos osia ei ole tasan kaksi, syöte ei kelpaa
     */
    static String[] erotteleRiviJaSarake(String riviSyote) {
        if (riviSyote.matches(".*\\s.*")) {
            return riviSyote.split("\\s+");
        }
        if (riviSyote.length() == 2) {
            return new String[] { riviSyote.substring(0, 1), riviSyote.substring(1) };
        }
        return new String[] { riviSyote };
    }
}
