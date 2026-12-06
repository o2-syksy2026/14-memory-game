package muistipeli;

import java.util.Random;
import java.util.Scanner;

/**
 * 4×4-muistipeli, jossa on kahdeksan paria (numerot 1–8).
 *
 * <p>
 * Pelaaja kirjoittaa paikan kahtena numerona ilman välilyöntiä.
 * Koordinaatit ovat 1-pohjaisia: {@code 11} on vasen yläkulma
 * (rivi 1, sarake 1) ja {@code 44} on oikea alakulma.
 * Taulukoiden indeksit ovat 0–3, joten syöte {@code 11} on
 * {@code korttipoyta[0][0]} ja syöte {@code 22} on {@code korttipoyta[1][1]}.
 * Syötteen ensimmäinen numero on rivi ({@code vaaka}) ja toinen on sarake
 * ({@code pysty}).
 *
 * <p>
 * {@link #onVapaaPaikka} ja {@link #main} ovat valmiit. Täytä {@link #arvoKortit}
 * ja {@link #aja}. Saat lisätä yksityisiä kenttiä ja apumetodeja.
 */
public class MuistipeliOhjelma {

    private int[][] korttipoyta = new int[4][4];
    private int[][] varatutpaikat = new int[4][4];

    /**
     * Tyhjentää laudan ja arpoo {@code parienMaara} paria.
     *
     * <p>
     * Parin numero {@code k} käy luvut {@code 1 .. parienMaara}. Jokainen numero
     * sijoitetaan kahteen eri vapaaseen ruutuun. Vapaa ruutu on sellainen, jolle
     * {@link #onVapaaPaikka} palauttaa {@code true}. Varatun ruudun
     * {@code varatutpaikat}-arvo on {@code -2} ja {@code korttipoyta}-arvo on
     * parin numero.
     *
     * @param parienMaara arvottavien parien määrä, pelissä 8
     */
    public void arvoKortit(int parienMaara) {
        for (int i = 0; i < korttipoyta.length; i++) {
            for (int j = 0; j < korttipoyta[i].length; j++) {
                korttipoyta[i][j] = 0;
                varatutpaikat[i][j] = -1;
            }
        }

        // TODO: arvo parit. Käytä new Random() ilman siementä, jotta lauta vaihtuu.
        // Indeksi tulee kutsusta random.nextInt(4): se palauttaa 0, 1, 2 tai 3,
        // eli jokaisen rivin ja sarakkeen. Jos ruutu ei ole vapaa, arvo uudet
        // indeksit. Sijoita kortti näin:
        //   korttipoyta[vaaka][pysty] = parin numero
        //   varatutpaikat[vaaka][pysty] = -2
        // Käytä parametria parienMaara. Älä kovakoodaa silmukkaa aina kahdeksaan,
        // vaikka peli kutsuukin metodia arvolla 8.
    }

    /**
     * Kertoo, voiko ruutuun vielä sijoittaa kortin.
     *
     * <p>
     * Ruutu on vapaa vain, kun {@code korttipoyta} on 0 ja {@code varatutpaikat}
     * on -1. Metodi on valmis: älä muuta sitä. Indeksit ovat taulukon indeksejä
     * 0–3, eivät pelaajan 1-pohjaisia paikkoja.
     *
     * @param vaaka rivin indeksi
     * @param pysty sarakkeen indeksi
     * @return {@code true} jos ruutuun voi sijoittaa kortin
     */
    public boolean onVapaaPaikka(int vaaka, int pysty) {
        if (korttipoyta[vaaka][pysty] == 0 && varatutpaikat[vaaka][pysty] == -1) {
            return true;
        }
        return false;
    }

    /**
     * Pelaa yhden pelin. Lukee siirrot {@link Scanner}-oliolla {@code System.in}-virrasta
     * ja tulostaa ruudukon {@code System.out}-virtaan.
     *
     * <p>
     * Kun vuoron molemmat kortit näkyvät, kutsu {@code Thread.sleep(1)} ennen kuin
     * ratkaiset vuoron. Huti kääntää kortit kiinni ja tulostaa ruudukon uudelleen
     * sellaisena kuin se oli ennen vuoroa. Pari jää auki.
     *
     * @throws InterruptedException jos {@code Thread.sleep(1)} keskeytetään
     */
    public void aja() throws InterruptedException {
        Scanner scan = new Scanner(System.in);

        // TODO: kutsu arvoKortit(8) ja pelaa, kunnes jokainen pari on löytynyt.
        // Paikka luetaan kokonaisena rivinä ja tulkitaan kahdeksi numeroksi.
        // 11 on rivi 1 ja sarake 1 eli korttipoyta[0][0].
        // 22 on rivi 2 ja sarake 2 eli korttipoyta[1][1].
        // Vähennä kummastakin numerosta 1, ennen kuin käytät sitä indeksinä.
        //
        // Tulosta ruudukko ja tekstit täsmälleen niin kuin readme.md kertoo.
        // Kun molemmat kortit on juuri tulostettu näkyviin, kutsu
        // Thread.sleep(1) ja vasta sitten piilota huti.
        // Älä sulje Scanneria: sen sulkeminen sulkisi System.in-virran.
    }

    /**
     * Käynnistää pelin.
     *
     * @param args ei käytössä
     * @throws InterruptedException jos pelin tauko keskeytetään
     */
    public static void main(String[] args) throws InterruptedException {
        MuistipeliOhjelma peli = new MuistipeliOhjelma();
        peli.aja();
    }
}
