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
        // TODO: Käynnistä peli laudalla new Lauta(4, 4). Lue siirrot
        // Scannerilla System.in-virrasta, tulosta System.out-virtaan ja anna
        // tauoksi Paaohjelma::nuku.
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Oikean pelin tauko. Kutsuu {@link Thread#sleep(long)}.
     *
     * @param millisekunnit odotuksen pituus, pelissä {@link #TAUKO_MILLISEKUNNIT}
     * @throws InterruptedException jos uni keskeytetään
     */
    public static void nuku(long millisekunnit) throws InterruptedException {
        // TODO: Kutsu Thread.sleep annetulla millisekuntimäärällä.
        // Pelissä määrä on TAUKO_MILLISEKUNNIT (1000). Älä kutsu tätä luokasta Lauta.
        throw new UnsupportedOperationException("TODO");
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
        // TODO: Tulosta ensin nämä rivit ja tyhjä rivi:
        // "Muistipeli"
        // "Laudalla on pareittain samoja kirjaimia. Käännä vuorossa kaksi korttia."
        // "Käännetyt merkit jäävät näkyviin sekunniksi. Pari jää auki, huti kääntyy kiinni."
        // "Anna rivi ja sarake peräkkäin, esimerkiksi 12 (myös 1 2 käy)."
        // Toista, kunnes lauta.onPeliOhi():
        // tulosta lauta.piirra() ja tyhjä rivi, kysy ensimmäinen kortti kehotteella
        // "Ensimmäinen kortti (rivi sarake): ", tulosta lauta uudelleen,
        // kysy toinen kortti kehotteella "Toinen kortti (rivi sarake): ".
        // Jos kysely palauttaa false, syöte loppui: palaa heti.
        // Tulosta lauta molemmat kortit näkyvissä, tyhjennä puskuri ja kutsu
        // tauko.odota(TAUKO_MILLISEKUNNIT). Katso onPari() ennen paataVuoro()-kutsua,
        // koska vuoron päättäminen nollaa auki olevien määrän. Tulosta lauta sen jälkeen.
        // Parista tulosta "Pari löytyi!", hutista "Ei paria, kortit kääntyvät takaisin."
        // Tulosta "Vuoroja: N" ja tyhjä rivi.
        // Kun peli on ohi, tulosta lauta ja
        // "Kaikki parit löytyivät N vuorolla."
        throw new UnsupportedOperationException("TODO");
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
        // TODO: Tulosta kehote ilman rivinvaihtoa ja lue kokonainen rivi.
        // Jos syöte loppui, tulosta tyhjä rivi ja "Syöte loppui." ja palauta false.
        // Trimmaa rivi. Tyhjä rivi tai rivi, josta ei saada kahta osaa:
        // tulosta "Anna rivi ja sarake, esimerkiksi 12." ja kysy uudestaan.
        // Osat tulevat metodista erotteleRiviJaSarake. Pelaajan numerot ovat
        // 1-pohjaisia: vähennä kummastakin 1 ennen lauta.kaannaYlos-kutsua.
        // "12" ja "1 2" tarkoittavat samaa ruutua, vasemman yläkulman oikeaa naapuria.
        // Jos osat eivät ole kokonaislukuja, tulosta "Anna rivi ja sarake kokonaislukuina."
        // Jos kaannaYlos heittää IllegalArgumentException tai IllegalStateException,
        // tulosta poikkeuksen viesti, tai "Siirto ei kelpaa." jos viesti on null tai tyhjä.
        // Virheellinen rivi ei kuluta vuoroa. Kun kääntäminen onnistuu, palauta true.
        throw new UnsupportedOperationException("TODO");
    }

    /**
     * Erottelee syötteestä rivin ja sarakkeen. Välilyöntiä ei tarvita:
     * {@code "12"} tarkoittaa riviä 1 ja saraketta 2. Myös {@code "1 2"} kelpaa.
     *
     * @param riviSyote pelaajan syöte ilman alku- ja loppuvälilyöntejä
     * @return osat; jos osia ei ole tasan kaksi, syöte ei kelpaa
     */
    static String[] erotteleRiviJaSarake(String riviSyote) {
        // TODO: Jos syötteessä on välilyönti, palauta se välilyönneillä jaettuna.
        // Jos syöte on tasan kaksi merkkiä eikä siinä ole välilyöntiä, palauta
        // ensimmäinen ja toinen merkki omina osinaan. "12" antaa osat "1" ja "2".
        // Muuten palauta yksialkioinen taulukko, jotta kutsuja hylkää rivin.
        throw new UnsupportedOperationException("TODO");
    }
}
