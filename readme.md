> [!NOTE]
> The English translation for this exercise can be found in [this file](./readme.en.md).

# Soveltava tehtävä: "Muistipeli"

Laudalla on 4×4 korttia kuvapuoli alaspäin. Korteissa on numerot 1–8, ja jokaista numeroa on tasan kaksi. Pelaaja kääntää vuorossa kaksi korttia. Ohjelma näyttää numerot ja kutsuu `Thread.sleep(1)`. Jos numerot ovat samat, kortit jäävät auki. Jos eivät, ne kääntyvät kiinni ja ruudukko tulostetaan uudelleen sellaisena kuin se oli ennen vuoroa. Peli päättyy, kun kaikki kahdeksan paria on löydetty, ja ohjelma kertoo vuorojen määrän.

Kirjoitat luokan [MuistipeliOhjelma](./src/main/java/muistipeli/MuistipeliOhjelma.java). Siinä on kentät `korttipoyta` ja `varatutpaikat`, molemmat `int[4][4]`. Metodit `onVapaaPaikka` ja `main` ovat valmiit. Täytä `arvoKortit` ja `aja`. Saat lisätä yksityisiä kenttiä ja apumetodeja, mutta älä muuta valmiiden kenttien, metodien ja parametrien nimiä tai tyyppejä.

## Koordinaatit ovat 1-pohjaisia

Pelaaja kirjoittaa paikan **kahtena numerona ilman välilyöntiä**. Ensimmäinen numero on rivi ja toinen on sarake.

| Syöte | Merkitys | Taulukon indeksi |
| --- | --- | --- |
| `11` | rivi 1, sarake 1 (vasen yläkulma) | `korttipoyta[0][0]` |
| `12` | rivi 1, sarake 2 | `korttipoyta[0][1]` |
| `22` | rivi 2, sarake 2 | `korttipoyta[1][1]` |
| `44` | rivi 4, sarake 4 (oikea alakulma) | `korttipoyta[3][3]` |

Rivien ja sarakkeiden numerot pelaajalle ovat 1, 2, 3 ja 4. Taulukon indeksit ovat 0, 1, 2 ja 3, joten indeksiksi jää syötteen numero miinus yksi. Metodissa `onVapaaPaikka(int vaaka, int pysty)` parametri `vaaka` on rivi ja `pysty` on sarake, ja kumpikin on jo taulukon indeksi.

`23` on rivi 2 ja sarake 3. Paikka kirjoitetaan aina yhteen, kuten `11`, `23` ja `44`. Rivi kelpaa vain, kun siinä on tasan nuo kaksi numeroa. `10` ja `01` eivät ole laudan paikkoja, koska numero 0 ei kelpaa. Yksi `int`-arvo ei voi säilyttää etunollaa, siksi paikat alkavat ykkösestä.

## Esimerkki vuorosta

Alla numerot on asetettu käsin tähän järjestykseen. Omassa pelissä `arvoKortit(8)` arpoo paikat joka ajolla uudelleen, mutta vuoron kulku on sama.

```
1 2 3 4
5 1 6 7
8 3 2 8
6 4 7 5
```

Alussa kaikki kortit ovat kiinni. Ruudukko on täsmälleen tämä teksti, myös viimeinen rivinvaihto. Yläreunan ja vasemman reunan numerot ovat pelaajan paikkoja, siis 1–4:

```
  1 2 3 4
1 # # # #
2 # # # #
3 # # # #
4 # # # #
```

Pelaaja antaa `12`. Rivi 1, sarake 2 on numero 2:

```
  1 2 3 4
1 # 2 # #
2 # # # #
3 # # # #
4 # # # #
```

Sitten hän antaa `13`. Molemmat numerot näkyvät:

```
  1 2 3 4
1 # 2 3 #
2 # # # #
3 # # # #
4 # # # #
```

Nyt ohjelma kutsuu `Thread.sleep(1)`. 2 ja 3 eivät ole pari, joten kortit käännetään kiinni ja **ruudukko tulostetaan uudelleen sellaisena kuin se oli ennen vuoroa**:

```
  1 2 3 4
1 # # # #
2 # # # #
3 # # # #
4 # # # #
Ei paria, kortit kääntyvät takaisin.
Vuoroja: 1
```

Seuraavalla vuorolla pelaaja antaa `11` ja `22`. Molemmat ovat numero 1. Ne jäävät auki:

```
  1 2 3 4
1 1 # # #
2 # 1 # #
3 # # # #
4 # # # #
Pari löytyi!
Vuoroja: 2
```

## Tehtävän aloittaminen

Forkkaa ensin tämä repositorio omaan GitHub-repositorioosi GitHubin **Fork**-painikkeella ja kloonaa vasta sitten oma forkkisi koneellesi:

```sh
git clone https://github.com/<oma-github-tunnuksesi>/14-memory-game.git
```

Avaa kloonattu projekti koodieditorissasi. Tarvitset Javan version 21. Pelin saat ajoon komennolla `./gradlew run` (Windowsissa `.\gradlew.bat run`) projektin juuresta.

Ohjelma lukee yhden rivin kerrallaan. Rivistä poistetaan alun ja lopun välilyönnit, ja jäljelle pitää jäädä tasan kaksi merkkiä, kummatkin väliltä 1–4. Virheellinen rivi kysytään uudestaan, eikä se kuluta vuoroa eikä käännä korttia. Jo auki olevaa korttia ei voi kääntää uudelleen: ei samassa vuorossa eikä sen jälkeen, kun pari on löytynyt. Hutin jälkeen kortin saa kääntää uudelleen.

## Testaaminen

Tehtävän osille on valmiit [JUnit](https://junit.org/)-yksikkötestit hakemistossa [src/test/java](./src/test/java/). Voit ajaa ne koodieditorissa ([VS Code](https://code.visualstudio.com/docs/java/java-testing), [Eclipse](https://www.vogella.com/tutorials/JUnitEclipse/article.html)) tai Gradlulla:

```
./gradlew test --tests ArvoKortitTesti       # unix
.\gradlew.bat test --tests ArvoKortitTesti   # windows
```

Lisää komennon loppuun `--info`, jos haluat tarkemmat tiedot. Saat kirjoittaa omia testejä, mutta älä muuta tai poista valmiita testejä.

Älä muuta valmiiden luokkien, metodien ja konstruktorien nimiä, parametreja tai paluuarvoja. Muuten testit eivät käänny. Alkuperäisen tiedoston saat takaisin komennolla `git restore <tiedoston polku>` tai kurssijärjestelmän **Palauta lähtökoodi** -toiminnolla.

Lähtökoodin testit eivät mene läpi, ennen kuin `arvoKortit` ja `aja` on toteutettu. `onVapaaPaikka` on valmis, joten sitä koskevat testit menevät läpi heti. Testit eivät nuku sekuntia: pelin ainoa odotus on `Thread.sleep(1)`.

## Palauttaminen ja pisteet

Jokaisella tehtävän osalla on kurssijärjestelmässä (https://jtjuslin.kapsi.fi/java) oma sivunsa, jonka koodikentissä on osan koodipohja. Kopioi ratkaisusi koodikenttiin tai kirjoita se suoraan niihin. **Testaa ilman palautusta** ajaa osan testit tallentamatta pisteitä, ja **Lähetä** palauttaa ratkaisun. Jokainen testiluokka hyväksytään vain, jos sen kaikki testit menevät läpi, ja pisteet jaetaan hyväksyttyjen testiluokkien mukaan.

**Pisteet kahdessa vaiheessa**

1. Kun ratkaisusi menee läpi kurssijärjestelmässä, saat osasta **puolet pisteistä**.
2. Pushaa lopuksi kaikki julkiseen GitHub-repositorioosi. Paina tämän jälkeen osan sivulla **Lähetä tarkistettavaksi** -nappia. Kun testit menevät läpi, saat osasta **täydet pisteet**. Repositorio saa jäädä julkiseksi.

GitHubissa ei ole arvioivaa YAML-tehtävävirtaa (GitHub Actions -workflowta), eikä `git push` käynnistä arviointia. Kun painat **Lähetä tarkistettavaksi**, kurssijärjestelmän botti hakee koodisi repositoriostasi ja tarkistaa sen samoilla testeillä. Molemmat vaiheet pitää tehdä ennen luvun määräaikaa. Voit lähettää ratkaisusi niin monta kertaa kuin tarvitset, ja voimaan jää paras tulos.


## Osa 1: arvo parit *(soveltava, 40 %)*

Avaa [MuistipeliOhjelma](./src/main/java/muistipeli/MuistipeliOhjelma.java) ja täytä `arvoKortit(int parienMaara)`. Metodin alku on valmis: se asettaa jokaiseen `korttipoyta`-ruutuun 0 ja jokaiseen `varatutpaikat`-ruutuun -1. Älä poista alustusta. Ennen kutsua `varatutpaikat` on nollia, joten `onVapaaPaikka` palauttaa `false`. Älä muuta `onVapaaPaikka`-metodia.

Sijoita parit näin:

1. Parin numero `k` käy luvut `1, 2, ..., parienMaara`. Numerolle 1 etsitään kaksi ruutua, sitten numerolle 2, ja niin edelleen. Pelissä metodia kutsutaan `arvoKortit(8)`, mutta parametrin pitää toimia muullakin arvolla: `arvoKortit(1)` jättää laudalle vain kaksi ykköstä.
2. Luo `Random random = new Random()` ilman sulkujen sisällä olevaa lukua. `new Random(1)` tekisi aina saman laudan.
3. Arvo rivin ja sarakkeen indeksi kutsulla `random.nextInt(4)`. Se palauttaa luvun 0, 1, 2 tai 3, eli jokaisen ruudun, myös vasemman yläkulman. `nextInt(1, 4)` palauttaa vain 1, 2 tai 3, joten rivi 0 ja sarake 0 jäisivät tyhjiksi.
4. Jos `onVapaaPaikka(vaaka, pysty)` on `false`, arvo uudet indeksit. Toista, kunnes ruutu on vapaa. Saman parin kaksi korttia eivät saa osua samaan ruutuun: toinen sijoitus tekee ruudusta varatun, joten seuraava arvonta ohittaa sen.
5. Sijoita kortti:

```java
korttipoyta[vaaka][pysty] = k;
varatutpaikat[vaaka][pysty] = -2;
```

Uusi kutsu tyhjentää vanhan laudan, koska alustus on silmukan edessä. Kahdeksan paria täyttää kaikki 16 ruutua. Kutakin numeroa 1–8 on tasan kaksi, ja jokaisen varatun ruudun `varatutpaikat`-arvo on -2.

Arvioinnissa ajetaan [ArvoKortitTesti](./src/test/java/muistipeli/ArvoKortitTesti.java).


## Osa 2: yksi vuoro *(soveltava, 40 %)*

Täytä `aja`. Luo `Scanner` näin: `new Scanner(System.in)`. Älä sulje sitä, koska sulkeminen sulkisi `System.in`-virran.

Kutsu ensin `arvoKortit(8)`. Pidä korttien näkyvyys omassa taulukossa, esimerkiksi `boolean[][] auki`. Älä nollaa `korttipoyta`-ruutua, kun kortti käännetään kiinni: numero tarvitaan, kun paria verrataan. Älä käytä `varatutpaikat`-taulukkoa näkyvyyden muistamiseen. Se kertoo vain, onko ruutu vapaa (`-1`) vai varattu arvonnan aikana (`-2`).

Tulosta ensin nämä rivit:

```
Muistipeli
Käännä vuorossa kaksi korttia. Pari jää auki, huti kääntyy kiinni.
Paikat ovat 1-pohjaisia ja kirjoitetaan kahtena numerona: 11 on vasen yläkulma, 22 on rivi 2 ja sarake 2, 44 on oikea alakulma.
```

Sitten toista, kunnes peli on ohi:

1. Tulosta ruudukko. Kiinni oleva ruutu on `#`. Auki oleva ruutu on kortin numero. Muoto on esimerkin mukainen: kaksi välilyöntiä, sarakkeiden numerot `1 2 3 4`, ja jokainen rivi alkaa rivin numerolla.
2. Kysy `Ensimmäinen kortti: ` ja lue yksi rivi. Hyväksy rivi vain, jos välilyöntien poistamisen jälkeen siinä on tasan kaksi merkkiä väliltä 1–4. Muuten tulosta `Anna kaksi numeroa väliltä 1–4, esimerkiksi 23.` ja kysy sama kortti uudestaan.
3. Muunna numerot indekseiksi vähentämällä yksi. Jos kortti on jo auki, tulosta `Kortti on jo auki.` ja kysy uudestaan. Muuten käännä se auki ja tulosta ruudukko.
4. Kysy `Toinen kortti: ` samoilla säännöillä.
5. Tulosta ruudukko, jossa molemmat juuri käännetyt numerot näkyvät. Kutsu sitten täsmälleen `Thread.sleep(1)`.
6. Jos numerot ovat samat, jätä kortit auki ja tulosta ruudukko sekä rivi `Pari löytyi!`. Jos eivät, käännä ne kiinni, tulosta ruudukko sellaisena kuin se oli ennen vuoroa ja tulosta `Ei paria, kortit kääntyvät takaisin.`
7. Kasvata vuorolaskuria yhdellä ja tulosta `Vuoroja: N`, jossa `N` on vuorojen määrä. Huti ja pari kuluttavat kumpikin yhden vuoron. Virheellinen rivi ja jo auki oleva kortti eivät kuluta vuoroa.

Jos syöte loppuu kesken kysymyksen, tulosta `Syöte loppui.` ja palaa metodista `aja`.

Arvioinnissa ajetaan [VuoroTesti](./src/test/java/muistipeli/VuoroTesti.java). Tämä osa tarvitsee myös osan 1, koska peli arpoo laudan itse.


## Osa 3: koko peli *(soveltava, 20 %)*

Jatka silmukkaa, kunnes jokainen ruutu on auki. Kun viimeinen pari löytyy, tulosta ruudukko vielä kerran niin, että kaikki numerot näkyvät eikä mukana ole merkkiä `#`. Heti ruudukon jälkeen tulostetaan

```
Kaikki parit löytyivät N vuorolla.
```

`N` on sama vuorojen määrä kuin viimeisessä `Vuoroja: N` -rivissä. Kahdeksan paria ilman hutia päättyy kahdeksaan vuoroon. Yksi huti ja sen jälkeen löydetyt parit päättyvät yhdeksään vuoroon.

Arvioinnissa ajetaan [PeliTesti](./src/test/java/muistipeli/PeliTesti.java).


## Lisenssi ja tekijät

Tämän tehtävän on laatinut Jukka Juslin kurssin aiempien tehtävärepositorioiden rakenteen pohjalta, ja se on lisensoitu [Creative Commons BY-NC-SA -lisenssillä](https://creativecommons.org/licenses/by-nc-sa/4.0/).
