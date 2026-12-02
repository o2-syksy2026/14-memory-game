# Soveltava tehtävä: "Muistipeli"

Laudalla on kortteja kuvapuoli alaspäin. Jokaisella kortilla on pari: sama kirjain esiintyy laudalla kahdesti. Pelaaja kääntää vuorossa kaksi korttia. Ohjelma tulostaa ruudukon, jossa käännetyt merkit näkyvät, ja odottaa sekunnin, jotta ne ehtii painaa mieleen. Jos kirjaimet ovat samat, kortit jäävät näkyviin. Jos eivät, ne kääntyvät takaisin ja ruudukko tulostetaan uudelleen sellaisena kuin se oli ennen vuoroa. Peli päättyy, kun kaikki parit on löydetty, ja ohjelma kertoo, montako vuoroa siihen kului.

Pelin säännöt ovat luokassa [Lauta](./src/main/java/muistipeli/Lauta.java). Yksittäinen kortti on luokassa [Kortti](./src/main/java/muistipeli/Kortti.java). Pääohjelma [Paaohjelma](./src/main/java/muistipeli/Paaohjelma.java) kysyy rivin ja sarakkeen, tulostaa laudan ja nukkuu sekunnin. Siksi sääntöjä voi testata ilman konsolia ja ilman odotusta.

Esimerkki on 4×4-lauta, kahdeksan paria kirjaimilla A–H. Alla olevat ruudut syntyvät, kun lauta luodaan siemenellä `7`. Alussa kaikki kortit ovat kiinni. `piirra` palauttaa juuri tämän tekstin, myös viimeisen rivinvaihdon:

```
  0 1 2 3
0 # # # #
1 # # # #
2 # # # #
3 # # # #
```

Pelaaja kääntää ensin kohdan (rivi 0, sarake 2). Siinä on A, ja ruudukko tulostetaan heti:

```
  0 1 2 3
0 # # A #
1 # # # #
2 # # # #
3 # # # #
```

Sitten hän kääntää kohdan (0, 0). Siinä on B. Molemmat merkit tulostetaan, jotta ne ehtii nähdä:

```
  0 1 2 3
0 B # A #
1 # # # #
2 # # # #
3 # # # #
```

Tässä kohdassa ohjelma kutsuu `Thread.sleep(1000)` eli odottaa yhden sekunnin. Kirjaimet eivät täsmää, joten kortit käännetään kiinni ja **sama ruudukko tulostetaan uudelleen sellaisena kuin se oli ennen vuoroa**:

```
  0 1 2 3
0 # # # #
1 # # # #
2 # # # #
3 # # # #
```

Seuraavalla vuorolla pelaaja kääntää A:n kohdat (0, 2) ja (1, 1). Merkit näkyvät sekunnin:

```
  0 1 2 3
0 # # A #
1 # A # #
2 # # # #
3 # # # #
```

Pari jää auki. Tauon jälkeen ruudukko tulostetaan uudelleen, ja A-parit ovat yhä näkyvissä. Kun kaikki parit on löydetty, sama lauta näyttää tältä. Täydellisessä pelissä vuoroja on 8, yksi jokaista paria kohti. Yllä oleva huti kasvattaa määrää yhdellä.

```
  0 1 2 3
0 B G A D
1 B A D E
2 C E G C
3 F H H F
```

Siemenellä 7 piilotetut kirjaimet ovat siis:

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

Avaa kloonattu projekti koodieditorissasi. Tarvitset Javan version 21. Pelin saat ajoon koodieditorissasi tai komennolla `./gradlew run` (Windowsissa `.\gradlew.bat run`). Aja komento projektin juuresta.

Saman laudan voi pelata uudestaan antamalla siemenen. Siemen `7` on yllä olevan esimerkin lauta:

```sh
./gradlew run --args="7"          # unix
.\gradlew.bat run --args="7"      # windows
```

Ohjelma kysyy kahta kokonaislukua, riviä ja saraketta. Indeksit alkavat nollasta. Virheellinen rivi kysytään uudestaan, eikä se kuluta vuoroa. Jos ensimmäinen kortti kelpasi ja toinen ei, ensimmäinen jää auki ja ohjelma kysyy vain toista korttia uudelleen.

## Testaaminen

Tehtävän osille on valmiit [JUnit](https://junit.org/)-yksikkötestit hakemistossa [src/test/java](./src/test/java/). Kunkin osan kohdalla kerrotaan, millä testiluokalla se arvioidaan. Voit ajaa testit koodieditorisi testaustyökalulla ([VS Code](https://code.visualstudio.com/docs/java/java-testing), [Eclipse](https://www.vogella.com/tutorials/JUnitEclipse/article.html)) tai [Gradlella](https://docs.gradle.org/current/userguide/java_testing.html), esimerkiksi:

```
./gradlew test --tests LautaAlustusTesti       # unix
.\gradlew.bat test --tests LautaAlustusTesti   # windows
```

Lisää komennon loppuun `--info`, jos haluat tarkemmat tiedot epäonnistuneista testeistä. Testien tekniseen toteutukseen ei tarvitse perehtyä. Saat kirjoittaa omia testejä lisää, mutta älä muuta tai poista valmiita testejä.

Älä muuta valmiiden luokkien, metodien ja konstruktorien nimiä, parametreja tai paluuarvojen tyyppejä, sillä silloin testit eivät käänny. Saat tiedoston alkuperäisen version takaisin komennolla `git restore <tiedoston polku>` tai kurssijärjestelmän **Palauta lähtökoodi** -toiminnolla.

Saat lisätä yksityisiä apumetodeja ja yksityisiä apuluokkia. Älä siirrä sääntöjä pääohjelmaan: testit kutsuvat `Kortti`- ja `Lauta`-luokkia suoraan. Älä laita `Thread.sleep`-kutsua lautaan. Sekunnin odotus on valmiina pääohjelmassa, ja testit eivät nuku sitä.

## Palauttaminen ja pisteet

Jokaisella tehtävän osalla on kurssijärjestelmässä (https://jtjuslin.kapsi.fi/java) oma sivunsa, jonka koodikentissä on osan koodipohja. Kopioi ratkaisusi koodikenttiin tai kirjoita se suoraan niihin. **Testaa ilman palautusta** ajaa osan testit tallentamatta pisteitä, ja **Lähetä** palauttaa ratkaisun. Jokainen testiluokka hyväksytään vain, jos sen kaikki testit menevät läpi, ja pisteet jaetaan hyväksyttyjen testiluokkien mukaan.

**Pisteet kahdessa vaiheessa**

1. Kun ratkaisusi menee läpi kurssijärjestelmässä, saat osasta **puolet pisteistä**.
2. Pushaa lopuksi kaikki julkiseen GitHub-repositorioosi. Paina tämän jälkeen osan sivulla **Lähetä tarkistettavaksi** -nappia. Kun testit menevät läpi, saat osasta **täydet pisteet**. Repositorio saa jäädä julkiseksi.

GitHubissa ei ole arvioivaa YAML-tehtävävirtaa (GitHub Actions -workflowta), eikä `git push` käynnistä arviointia. Kun painat **Lähetä tarkistettavaksi**, kurssijärjestelmän botti hakee koodisi repositoriostasi ja tarkistaa sen samoilla testeillä. Molemmat vaiheet pitää tehdä ennen luvun määräaikaa. Voit lähettää ratkaisusi niin monta kertaa kuin tarvitset, ja voimaan jää paras tulos.


## Miten vuoro etenee

Yksi vuoro on kahden kortin kääntäminen. Laskuri kasvaa vasta, kun vuoro päätetään, oli tulos pari tai huti. Odotus on käyttöliittymän asia: `Paaohjelma` tekee sen, `Lauta` ei.

1. `kaannaYlos(rivi, sarake)` kääntää ensimmäisen kuvapuoli alaspäin olevan kortin. Pääohjelma tulostaa ruudukon heti, jotta merkki näkyy.
2. `kaannaYlos(rivi, sarake)` kääntää toisen kortin. Pääohjelma tulostaa ruudukon uudelleen. Molemmat merkit näkyvät.
3. Pääohjelma kutsuu `tauko.odota(TAUKO_MILLISEKUNNIT)`. Vakio on `1000`. Oikeassa pelissä tauko on metodi `nuku`, joka kutsuu `Thread.sleep(1000)`. Testit antavat tauon, joka ei nuku.
4. `onPari()` on nyt `true`, jos merkeissä on sama kirjain, ja muuten `false`.
5. `paataVuoro()` päättää vuoron. Pari jää auki. Huti kääntää molemmat kortit takaisin. Laskuri kasvaa yhdellä, ja `onPari()` on sen jälkeen taas `false`.
6. Pääohjelma tulostaa ruudukon heti tauon jälkeen. Jos kortit eivät olleet pari, tuloste on sama ruudukko kuin ennen vuoroa: vain aiemmin löydetyt parit ovat auki, ja tämän vuoron kortit ovat taas `#`. Jos ne olivat pari, pari jää näkyviin ja ruudukko tulostetaan siten.

`onPeliOhi()` on `true`, kun jokainen kortti on kuvapuoli ylöspäin eikä vuoro ole kesken. Viimeisen parin kääntäminen ei siis vielä päätä peliä: vuoro pitää päättää.

`Kortti` ei tarkista näitä sääntöjä. Sen `kaannaYlos` ja `kaannaAlas` vain vaihtavat kortin oman tilan. `Lauta` päättää, saako kortin kääntää.

Virheellinen siirto heittää poikkeuksen eikä muuta laskuria. `kaannaYlos` tarkistaa asiat tässä järjestyksessä:

1. Jos rivi tai sarake on laudan ulkopuolella, heitä `IllegalArgumentException`.
2. Jos kortti on jo kuvapuoli ylöspäin, heitä `IllegalArgumentException`. Tämä koskee sekä juuri käännettyä korttia että aiemmin löydettyä paria. Samojen koordinaattien syöttäminen kahdesti jää siis tähän kohtaan.
3. Jos kaksi korttia odottaa jo vuoron päättämistä, heitä `IllegalStateException`. Kolmatta korttia ei saa kääntää ennen `paataVuoro`-kutsua.

`paataVuoro` heittää `IllegalStateException`, jos kortteja ei ole käännetty kahta. `onPari` ei heitä poikkeusta: se palauttaa `false`, jos kahta korttia ei ole auki.

Poikkeuksen viestin saa kirjoittaa itse. Pääohjelma tulostaa viestin pelaajalle, joten kirjoita se suomeksi. Testit tarkistavat poikkeuksen tyypin, eivät viestin sanaa.

Tulosteen järjestyksen tarkistaa [PaaohjelmaTesti](./src/test/java/muistipeli/PaaohjelmaTesti.java). Hutivuorossa testit näkevät ensin paljastusruudukon ja tauon jälkeen alkuperäisen ruudukon. Parivuorossa merkit näkyvät yhä tauon jälkeen. Testi ei kutsu `Thread.sleep`, mutta tarkistaa että odotettu aika on `1000` millisekuntia.


## Laudan piirtäminen

`piirra` palauttaa merkkijonon eikä tulosta mitään. Ruutu on merkki `#`, kun kortti on kiinni, ja kortin merkki, kun se on auki. Vakio `Lauta.KUVAPUOLI_ALAS` on tämä merkki.

Ensimmäisellä rivillä on kaksi välilyöntiä ja sarakkeiden indeksit yhdellä välilyönnillä erotettuna. Jokainen seuraava rivi alkaa rivin indeksillä, sitten välilyönti ja ruudut välilyönnillä erotettuna. Jokainen rivi päättyy rivinvaihtoon, myös viimeinen. Indeksit alkavat nollasta.

2×2-lauta kiinni:

```
  0 1
0 # #
1 # #
```

Kun vuoron molemmat kortit on käännetty eivätkä ne ole pari, ruudukko näyttää merkit ennen ratkaisua. Siemenellä 1 paikoissa (0, 0) ja (0, 1) ovat B ja A:

```
  0 1
0 B A
1 # #
```

Tauon ja hutivuoron jälkeen ruudukko on taas:

```
  0 1
0 # #
1 # #
```

Kun alarivin vasen kortti ja ylärivin oikea kortti ovat pari A ja vuoro on päätetty, ne jäävät näkyviin:

```
  0 1
0 # A
1 A #
```

Rivejä ja sarakkeita on enintään 9, jotta jokainen indeksi on yksi merkki ja sarakkeet pysyvät kohdakkain. Merkit ovat kirjaimet A–Z, joten pareja on enintään 26.


## Sekoitus

Konstruktorissa parit rakennetaan näissä vaiheissa. Samat kommentit ovat valmiina koodissa.

1. **Vaihe 1:** lasketaan parien määrä = `rivit * sarakkeet / 2`.
2. **Vaihe 2:** valitaan merkit. Ensimmäinen pari on A, seuraava B, ja niin edelleen.
3. **Vaihe 3:** lisätään jokainen merkki listaan kahdesti, järjestyksessä A, A, B, B, C, C.
4. **Vaihe 4:** sekoitetaan Fisher–Yates-algoritmilla `Random`-siemenellä. Metodi `sekoita` käy indeksin arvosta `koko - 1` alaspäin lukuun 1. Arvo `vaihto` väliltä `0 .. indeksi` kutsulla `satunnainen.nextInt(indeksi + 1)` ja vaihda kohdat keskenään. Kun `indeksi` on 1, jäljellä on enää kohta 0, eikä sitä tarvitse käydä erikseen. Älä kutsu `nextInt(0)`: se heittää poikkeuksen.
5. **Vaihe 5:** sijoitetaan kortit ruudukkoon riveittäin vasemmalta oikealle. Paikka `(rivi, sarake)` saa listan indeksin `rivi * sarakkeet + sarake`.

Kirjoita silmukka itse metodiin `sekoita`. Sama `java.util.Random`-siemen tuottaa aina saman listan, koska `Random` on deterministinen. Testit luovat generaattorin kutsulla `new Random(siemen)`.

**Esimerkki.** Lista on `A, B, C, D` ja siemen on 1. `Random` antaa nämä arvot:

1. `indeksi = 3`, `nextInt(4)` on 2. Vaihda kohdat 3 ja 2. Lista on `A, B, D, C`.
2. `indeksi = 2`, `nextInt(3)` on 1. Vaihda kohdat 2 ja 1. Lista on `A, D, B, C`.
3. `indeksi = 1`, `nextInt(2)` on 0. Vaihda kohdat 1 ja 0. Lista on `D, A, B, C`.

Jos lähtölista on parien lista `A, A, B, B` ja siemen on 1, samat vaihdot tuottavat järjestyksen `B, A, A, B`. Konstruktori asettaa sen 2×2-laudalle riveittäin:

```
B A
A B
```

Siemenellä 7 neljän kortin `A, B, C, D` järjestys on `A, B, D, C`. Huomaa, että kahden saman kirjaimen vaihto ei näy lopputuloksessa, vaikka indeksi vaihtui. Siksi sekoitus pitää tarkistaa myös erilaisilla merkeillä, ei vain valmiista laudasta.


## Osa 1: kortti, lauta ja sekoitus *(soveltava, 40 %)*

Toteuta [Kortti](./src/main/java/muistipeli/Kortti.java) ja [Lauta](./src/main/java/muistipeli/Lauta.java)-luokasta konstruktori, `sekoita` ja `haeKortti`. Jätä nimet, parametrit ja paluutyypit ennalleen. Konstruktorissa vaiheet 1–5 on kommentoitu valmiiksi: täytä ne siinä järjestyksessä.

* `Kortti(String merkki)` tallentaa merkin ja jättää kortin kuvapuoli alaspäin. Heitä `IllegalArgumentException`, jos merkki on `null` tai tyhjä. Pelkät välilyönnit ovat tyhjä merkki.
* `haeMerkki` palauttaa merkin.
* `onkoKuvapuoliYlos` palauttaa `true`, kun kuvapuoli on ylöspäin.
* `kaannaYlos` kääntää kuvapuolen ylös. Toinen kutsu ei muuta korttia.
* `kaannaAlas` kääntää kuvapuolen alas. Toinen kutsu ei muuta korttia.
* `Lauta(int rivit, int sarakkeet, Random satunnainen)` tarkistaa argumentit ja tekee vaiheet 1–5. Heitä `IllegalArgumentException`, jos rivejä tai sarakkeita ei ole välillä 1–9, jos `satunnainen` on `null`, jos ruutuja on pariton määrä tai jos pareja on yli 26.
* `sekoita(List<Kortti> kortit, Random satunnainen)` sekoittaa listan paikallaan yllä kuvatulla silmukalla. Heitä `IllegalArgumentException`, jos lista tai `satunnainen` on `null`. Yhden kortin lista ja tyhjä lista jäävät ennalleen.
* `haeKortti(int rivi, int sarake)` palauttaa ruudussa olevan kortin, saman olion joka laudalla on. Heitä `IllegalArgumentException`, jos paikka on ulkopuolella.

Metodit `haeRivit`, `haeSarakkeet` ja `haeVuorot` ovat valmiina. Älä muuta niitä.

Arvioinnissa ajetaan testiluokka [LautaAlustusTesti](./src/test/java/muistipeli/LautaAlustusTesti.java). Testit tarkistavat kortin tilan, hylätyt argumentit, parien määrän, siemenen 1 ja 7 sekoituksen sekä sen, että sama siemen rakentaa saman laudan.

[ParitTesti](./src/test/java/muistipeli/ParitTesti.java) tarkistaa lisäksi, että jokainen merkki on jaettu laudalle tasan kahdesti, kortteja on `rivit * sarakkeet` eikä yhtään paria puutu. Kun kaikki parit on löydetty, `piirra` näyttää jokaisen merkin kahdesti eikä ruudukossa ole enää merkkiä `#`.


## Osa 2: vuorot ja virheelliset siirrot *(soveltava, 40 %)*

Toteuta samaan `Lauta`-luokkaan vuoron metodit. Muista osan 1 tarkistusjärjestys. Älä kutsu `Thread.sleep`-metodia: pääohjelma odottaa sen jälkeen, kun molemmat kortit näkyvät ruudukossa.

* `kaannaYlos(int rivi, int sarake)` kääntää kuvapuoli alaspäin olevan kortin ja liittää sen kesken olevaan vuoroon.
* `onPari` palauttaa `true` vain, kun vuorossa on tasan kaksi korttia ja niiden merkit ovat samat.
* `paataVuoro` päättää vuoron. Huti kääntää molemmat kortit kiinni, pari jättää ne auki. Kasvata `vuorolaskuri` yhdellä ja tyhjennä vuoron kortit. Heitä `IllegalStateException`, jos kortteja ei ole kahta.
* `onPeliOhi` palauttaa `true`, kun jokainen kortti on kuvapuoli ylöspäin ja vuoro ei ole kesken.

Aiemmin hutina käännetyt kortit saa kääntää uudelleen. Löydettyä paria ei saa. Kaksi osumaa kuluttaa kaksi vuoroa. Yksi huti ja sen jälkeen löydetyt parit kuluttavat yhden vuoron enemmän kuin pareja on.

Arvioinnissa ajetaan testiluokka [PelisaannotTesti](./src/test/java/muistipeli/PelisaannotTesti.java). Testit pelaavat 2×2-lautaa, 4×4-esimerkkilautaa ja yhden parin lautaa. Ne tarkistavat myös laudan ulkopuolisen paikan, jo auki olevan kortin, kolmannen kortin ja liian aikaisen `paataVuoro`-kutsun.


## Osa 3: laudan tulostus *(soveltava, 20 %)*

Toteuta `piirra`. Käytä kiinni olevalle kortille merkkiä `KUVAPUOLI_ALAS`. Älä tulosta laudasta `System.out`-virtaan: palauta merkkijono, jonka pääohjelma tulostaa.

Ennen vuoron päättämistä ruudukon pitää näyttää käännetyt merkit. Parin päättämisen jälkeen merkit jäävät ruudukkoon. Hutin jälkeen ne ovat taas piilossa, ja ruudukko on muuten sama kuin ennen vuoroa.

Osa tulostuksen testeistä kääntää kortteja `Kortti.kaannaYlos`-metodilla sen jälkeen, kun `haeKortti` on palauttanut laudan kortin. Osa käyttää `Lauta.kaannaYlos`- ja `paataVuoro`-metodeja. Siemenellä 7 luodun laudan ruudut ovat samat kuin tämän ohjeen esimerkeissä.

Arvioinnissa ajetaan testiluokka [LautaTulostusTesti](./src/test/java/muistipeli/LautaTulostusTesti.java).

Pääohjelmaa ei tarvitse muuttaa. Se kutsuu `piirra`, `kaannaYlos`, `onPari`, `paataVuoro`, `haeVuorot` ja `onPeliOhi`, ja niiden välissä `nuku` eli `Thread.sleep(1000)`. Kun osat 1–3 toimivat, `./gradlew run --args="7"` pelaa tämän ohjeen laudalla ja jokainen vuoro näkyy sekunnin ennen ratkaisua.


## Lisenssi ja tekijät

Tämän tehtävän on laatinut Jukka Juslin kurssin aiempien tehtävärepositorioiden rakenteen pohjalta, ja se on lisensoitu [Creative Commons BY-NC-SA -lisenssillä](https://creativecommons.org/licenses/by-nc-sa/4.0/).
