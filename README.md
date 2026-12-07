English version: [english/README.md](english/README.md)

# Soveltava tehtävä: "Muistipeli"

Laudalla on kortteja kuvapuoli alaspäin. Jokaisella kirjaimella on pari: sama kirjain on laudalla kahdesti. Pelaaja kääntää vuorossa kaksi korttia. Ohjelma näyttää merkit sekunnin ajan. Jos kirjaimet ovat samat, kortit jäävät auki. Jos eivät, ne kääntyvät kiinni ja ruudukko tulostetaan uudelleen sellaisena kuin se oli ennen vuoroa. Peli päättyy, kun kaikki parit on löydetty, ja ohjelma kertoo vuorojen määrän.

Sinä kirjoitat luokat [Kortti](./src/main/java/muistipeli/Kortti.java), [Lauta](./src/main/java/muistipeli/Lauta.java) ja [Paaohjelma](./src/main/java/muistipeli/Paaohjelma.java), myös niiden kentät. Rajapinta [Tauko](./src/main/java/muistipeli/Tauko.java) on valmis. Pääohjelma kysyy rivin ja sarakkeen, tulostaa ruudukon ja kutsuu `Thread.sleep(1000)`. Älä siirrä odotusta lautaan.

## Esimerkki vuorosta

Alla oleva 2×2-lauta on esimerkki, jossa merkit on asetettu käsin tähän järjestykseen:

```
B A
A B
```

Kun ajat `./gradlew run`, lauta on 4×4 ja paikat arvotaan joka kerralla uudelleen. Vuoron kulku on silti sama.

Alussa kaikki kortit ovat kiinni. `piirra` palauttaa tämän tekstin, myös viimeisen rivinvaihdon:

```
  0 1
0 # #
1 # #
```

Pelaaja antaa ensin `0 0`. Ruutuun ilmestyy B:

```
  0 1
0 B #
1 # #
```

Sitten hän antaa `0 1`. Molemmat merkit näkyvät:

```
  0 1
0 B A
1 # #
```

Nyt ohjelma odottaa yhden sekunnin (`Thread.sleep(1000)`). B ja A eivät ole pari, joten kortit käännetään kiinni ja **ruudukko tulostetaan uudelleen sellaisena kuin se oli ennen vuoroa**:

```
  0 1
0 # #
1 # #
Ei paria, kortit kääntyvät takaisin.
Vuoroja: 1
```

Seuraavalla vuorolla pelaaja antaa `0 1` ja `1 0`. Molemmat ovat A. Ne näkyvät sekunnin, jäävät auki, ja ruudukko tulostetaan uudelleen:

```
  0 1
0 # A
1 A #
Pari löytyi!
Vuoroja: 2
```

Ohjeen 4×4-kuvissa merkit ovat tässä järjestyksessä, riveittäin. Omassa pelissä järjestys on satunnainen.

```
B G A D
B A D E
C E G C
F H H F
```

## Tehtävän aloittaminen

Forkkaa ensin tämä repositorio omaan GitHub-repositorioosi GitHubin **Fork**-painikkeella ja kloonaa vasta sitten oma forkkisi koneellesi:

```sh
git clone https://github.com/<oma-github-tunnuksesi>/14-memory-game.git
```

Avaa kloonattu projekti koodieditorissasi. Tarvitset Javan version 21. Pelin saat ajoon komennolla `./gradlew run` (Windowsissa `.\gradlew.bat run`) projektin juuresta.

Ohjelma kysyy kahta kokonaislukua, riviä ja saraketta. Indeksit alkavat nollasta. Esimerkiksi vasen yläkulma on `0 0`. Virheellinen rivi kysytään uudestaan, eikä se kuluta vuoroa.

## Testaaminen

Tehtävän osille on valmiit [JUnit](https://junit.org/)-yksikkötestit hakemistossa [src/test/java](./src/test/java/). Voit ajaa ne koodieditorissa ([VS Code](https://code.visualstudio.com/docs/java/java-testing), [Eclipse](https://www.vogella.com/tutorials/JUnitEclipse/article.html)) tai Gradlulla:

```
./gradlew test --tests LautaAlustusTesti       # unix
.\gradlew.bat test --tests LautaAlustusTesti   # windows
```

Lisää komennon loppuun `--info`, jos haluat tarkemmat tiedot. Saat kirjoittaa omia testejä, mutta älä muuta tai poista valmiita testejä.

Älä muuta valmiiden luokkien, metodien ja konstruktorien nimiä, parametreja tai paluuarvoja. Muuten testit eivät käänny. Alkuperäisen tiedoston saat takaisin komennolla `git restore <tiedoston polku>` tai kurssijärjestelmän **Palauta lähtökoodi** -toiminnolla.

Saat lisätä yksityisiä apumetodeja. Älä siirrä sääntöjä pääohjelmaan ja älä kutsu `Thread.sleep`-metodia luokassa `Lauta`. Testit eivät odota sekuntia: ne antavat pääohjelmalle tauon, joka ei nuku. Oikea peli kutsuu metodia `nuku`, joka tekee `Thread.sleep(1000)`.

## Palauttaminen ja pisteet

Jokaisella tehtävän osalla on kurssijärjestelmässä (https://jtjuslin.kapsi.fi/java) oma sivunsa, jonka koodikentissä on osan koodipohja. Kopioi ratkaisusi koodikenttiin tai kirjoita se suoraan niihin. **Testaa ilman palautusta** ajaa osan testit tallentamatta pisteitä, ja **Lähetä** palauttaa ratkaisun. Jokainen testiluokka hyväksytään vain, jos sen kaikki testit menevät läpi, ja pisteet jaetaan hyväksyttyjen testiluokkien mukaan.

**Pisteet kahdessa vaiheessa**

1. Kun ratkaisusi menee läpi kurssijärjestelmässä, saat osasta **puolet pisteistä**.
2. Pushaa lopuksi kaikki julkiseen GitHub-repositorioosi. Paina tämän jälkeen osan sivulla **Lähetä tarkistettavaksi** -nappia. Kun testit menevät läpi, saat osasta **täydet pisteet**. Repositorio saa jäädä julkiseksi.

GitHubissa ei ole arvioivaa YAML-tehtävävirtaa (GitHub Actions -workflowta), eikä `git push` käynnistä arviointia. Kun painat **Lähetä tarkistettavaksi**, kurssijärjestelmän botti hakee koodisi repositoriostasi ja tarkistaa sen samoilla testeillä. Molemmat vaiheet pitää tehdä ennen luvun määräaikaa. Voit lähettää ratkaisusi niin monta kertaa kuin tarvitset, ja voimaan jää paras tulos.


## Osa 1: kortti *(soveltava, 20 %)*

Avaa [Kortti](./src/main/java/muistipeli/Kortti.java). Täytä jokainen `TODO` juuri kommentin mukaan.

* Konstruktori tallentaa merkin. Jos merkki on `null`, `""` tai pelkkiä välilyöntejä (`isBlank()`), heitä `IllegalArgumentException`. Uusi kortti on kiinni: `kuvapuoliYlos` jää `false`.
* `haeMerkki` palauttaa kentän `merkki`.
* `onkoKuvapuoliYlos` palauttaa kentän `kuvapuoliYlos`.
* `kaannaYlos` asettaa `kuvapuoliYlos = true`. Toinen kutsu ei haittaa.
* `kaannaAlas` asettaa `kuvapuoliYlos = false`.

Arvioinnissa ajetaan [LautaAlustusTesti](./src/test/java/muistipeli/LautaAlustusTesti.java) kortin osalta. Osa luokan testeistä vaatii myös osan 2.


## Osa 2: arvo parit laudalle *(soveltava, 30 %)*

Avaa [Lauta](./src/main/java/muistipeli/Lauta.java). Toteutat molemmat konstruktorit, kentät, metodit `haeRivit`, `haeSarakkeet`, `haeVuorot` ja `haeKortti` sekä yksityiset tarkistukset `tarkistaKoko` ja `tarkistaRajat`. Toinen konstruktori `Lauta(int rivit, int sarakkeet, String[] merkit)` asettaa testien antamat merkit riveittäin. Älä muuta metodien nimiä, parametreja tai paluutyyppejä.

Kutsu konstruktorin alussa `tarkistaKoko`. Se hylkää laudan, jossa rivejä tai sarakkeita ei ole välillä 1–9, ruutuja on pariton määrä tai pareja tulisi yli 26.

Tee parit viidessä vaiheessa. Samat kommentit ovat koodissa.

1. **Vaihe 1:** laske `parienMaara = rivit * sarakkeet / 2`.
2. **Vaihe 2:** valitse merkit. Pari 0 on `"A"`, pari 1 on `"B"`, ja niin edelleen. Merkki syntyy näin: `String.valueOf((char) ('A' + pariIndeksi))`.
3. **Vaihe 3:** lisää jokainen merkki listaan `pakka` kahdesti. 2×2-laudalla lista on `A, A, B, B`.
4. **Vaihe 4:** tee lista vapaista paikoista. Jokainen paikka on `int[] { rivi, sarake }`. Käy kaikki rivit ja sarakkeet ja lisää paikka listaan. Luo sitten `Random arpa = new Random();` ilman sulkujen sisällä olevaa lukua. Silloin paikat vaihtuvat joka ajolla.
5. **Vaihe 5:** käy pakan merkit. Jokaiselle merkille arvo vapaa paikka ja sijoita kortti:

```java
int arvottu = arpa.nextInt(vapaat.size());
int[] paikka = vapaat.remove(arvottu);
kortit[paikka[0]][paikka[1]] = new Kortti(merkki);
```

`nextInt(vapaat.size())` antaa indeksin väliltä `0 .. vapaat.size() - 1`. `remove` poistaa sen paikan, joten samaan ruutuun ei tule kahta korttia. Seuraavalla kierroksella lista on lyhyempi, ja `nextInt` pitää kutsua uudella koolla.

Pieni esimerkki. Vapaat paikat ovat `(0,0)`, `(0,1)`, `(1,0)`, `(1,1)`. Jos `nextInt(4)` palauttaa 2, poistetaan `(1,0)` ja siihen laitetaan seuraava merkki. Jäljelle jää kolme paikkaa.

Testit eivät vertaa korttien paikkoja arvottuun lautaan. Ne tarkistavat, että jokaista merkkiä on tasan kaksi, kortteja on `rivit * sarakkeet` ja kaikki alkavat kiinni. Lisäksi ne tarkistavat, etteivät kaikki arvotut laudat ole samanlaisia.

[ParitTesti](./src/test/java/muistipeli/ParitTesti.java) tekee saman tarkistuksen ja pelaa sen jälkeen kaikki parit. Kun peli on ohi, ruudukossa ei saa olla merkkiä `#` ja jokainen kirjain näkyy kahdesti. Tämä testi menee läpi vasta, kun myös osat 3 ja 4 toimivat.


## Osa 3: vuorot *(soveltava, 30 %)*

Toteuta `kaannaYlos`, `onPari`, `paataVuoro` ja `onPeliOhi`. Lisää luokkaan nämä kentät:

* `aukiOlevia` kertoo, kuinka monta korttia tässä vuorossa on jo käännetty (0, 1 tai 2).
* `ensimmaisenRivi` ja `ensimmaisenSarake` ovat ensimmäisen kortin paikka.
* `toisenRivi` ja `toisenSarake` ovat toisen kortin paikka.
* `vuorolaskuri` kasvaa, kun vuoro päätetään.

`kaannaYlos(rivi, sarake)` tekee nämä asiat tässä järjestyksessä:

1. Kutsu `tarkistaRajat(rivi, sarake)`. Ulkopuolinen paikka heittää `IllegalArgumentException`.
2. Hae `Kortti kortti = kortit[rivi][sarake]`.
3. Jos `kortti.onkoKuvapuoliYlos()` on tosi, heitä `IllegalArgumentException` viestillä `"Kortti on jo kuvapuoli ylöspäin."`.
4. Jos `aukiOlevia` on jo 2, heitä `IllegalStateException` viestillä `"Päätä vuoro ennen uuden kortin kääntämistä."`.
5. Kutsu `kortti.kaannaYlos()`.
6. Jos `aukiOlevia` on 0, tallenna rivi ja sarake ensimmäisen kortin kenttiin. Muuten tallenna ne toisen kortin kenttiin.
7. Kasvata `aukiOlevia` yhdellä.

`onPari` palauttaa `false`, jos `aukiOlevia` ei ole 2. Muuten vertaa kahden kortin `haeMerkki()`-tuloksia ja palauta `true` vain, jos ne ovat samat.

`paataVuoro` heittää `IllegalStateException` viestillä `"Käännä kaksi korttia ennen vuoron päättämistä."`, jos auki ei ole kahta korttia. Jos `onPari()` on epätosi, kutsu `kaannaAlas` molemmille korteille. Aseta `aukiOlevia` nollaksi ja kasvata `vuorolaskuri` yhdellä. Pari jää auki, koska niitä ei käännetä takaisin.

`onPeliOhi` palauttaa `false`, jos `aukiOlevia` ei ole 0. Muuten käy kaikki ruudut. Jos jonkin kortin kuvapuoli ei ole ylhäällä, palauta `false`. Jos kaikki ovat auki, palauta `true`.

Aiemmin hutina käännetyn kortin saa kääntää uudelleen. Löydettyä paria ei saa. Yksi huti ja sen jälkeen löydetyt parit kuluttavat yhden vuoron enemmän kuin pareja on.

Arvioinnissa ajetaan [PelisaannotTesti](./src/test/java/muistipeli/PelisaannotTesti.java).


## Osa 4: ruudukon tulostus *(soveltava, 20 %)*

`piirra` palauttaa merkkijonon. Älä kutsu `System.out`-tulostusta. Kirjoita silmukat itse. Ruudun merkki valitaan näin:

* jos kortti on auki, lisää `kortti.haeMerkki()`
* muuten lisää `KUVAPUOLI_ALAS` (merkki `#`)

Ennen `paataVuoro`-kutsua ruudukon pitää näyttää juuri käännetyt merkit. Parin jälkeen ne jäävät näkyviin. Hutin jälkeen ruudukko on sama kuin ennen vuoroa.

Arvioinnissa ajetaan [LautaTulostusTesti](./src/test/java/muistipeli/LautaTulostusTesti.java). [PaaohjelmaTesti](./src/test/java/muistipeli/PaaohjelmaTesti.java) tarkistaa koko tulosteen: ensin paljastusruudukko, sitten tauko, ja hutin jälkeen alkuperäinen ruudukko. Testi ei nuku sekuntia, mutta tarkistaa että tauon pituus on `1000` millisekuntia.

Kun osat toimivat, `./gradlew run` pelaa 4×4-lautaa. Jokainen vuoro näyttää kaksi merkkiä sekunnin ajan. Huti tulostaa sen jälkeen vanhan ruudukon. Pari jää auki.


## Lisenssi ja tekijät

Tämän tehtävän on laatinut Jukka Juslin kurssin aiempien tehtävärepositorioiden rakenteen pohjalta, ja se on lisensoitu [Creative Commons BY-NC-SA -lisenssillä](https://creativecommons.org/licenses/by-nc-sa/4.0/).
