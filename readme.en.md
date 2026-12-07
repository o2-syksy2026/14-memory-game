> [!NOTE]
> Suomenkielinen tehtävänanto on tiedostossa [readme.md](./readme.md).

# Applied exercise: "Memory game"

The board has 4×4 cards face down. The cards show the numbers 1–8, and each number is on the board twice. The player turns two cards on a turn. The program shows the numbers and calls `Thread.sleep(1)`. If the numbers match, the cards stay face up. If they do not, they turn face down and the grid is printed again as it was before the turn. The game ends when all eight pairs have been found, and the program reports the number of turns.

You write the class [MuistipeliOhjelma](./src/main/java/muistipeli/MuistipeliOhjelma.java). It has the fields `korttipoyta` and `varatutpaikat`, both `int[4][4]`. The methods `onVapaaPaikka` and `main` are finished. Fill in `arvoKortit` and `aja`. You may add private fields and helper methods, but do not change the names or types of the given fields, methods, or parameters.

The program's printed text is in Finnish, because the tests compare those exact lines. The strings are quoted below.

## Coordinates are 1-based

The player types a position as **two digits with no space**. The first digit is the row and the second is the column.

| Input | Meaning | Array index |
| --- | --- | --- |
| `11` | row 1, column 1 (top-left) | `korttipoyta[0][0]` |
| `12` | row 1, column 2 | `korttipoyta[0][1]` |
| `22` | row 2, column 2 | `korttipoyta[1][1]` |
| `44` | row 4, column 4 (bottom-right) | `korttipoyta[3][3]` |

The numbers the player sees are 1, 2, 3, and 4. The array indexes are 0, 1, 2, and 3, so the index is the typed digit minus one. In `onVapaaPaikka(int vaaka, int pysty)` the parameter `vaaka` is the row and `pysty` is the column, and both are already array indexes.

`23` is row 2, column 3. A position is always written as two digits together, as in `11`, `23`, and `44`. A line is accepted only when it is exactly those two digits. `10` and `01` are off the board, because the digit 0 is not a position. A single `int` cannot keep a leading zero, which is why the player's numbers start at 1.

## One turn, as an example

The numbers below were placed by hand in this order. In your own game `arvoKortit(8)` chooses the places again on every run, but the turn works the same way.

```
1 2 3 4
5 1 6 7
8 3 2 8
6 4 7 5
```

At the start every card is face down. The grid is exactly this text, including the newline after the last line. The numbers along the top and the left are the player's positions, 1–4:

```
  1 2 3 4
1 # # # #
2 # # # #
3 # # # #
4 # # # #
```

The player enters `12`. Row 1, column 2 is the number 2:

```
  1 2 3 4
1 # 2 # #
2 # # # #
3 # # # #
4 # # # #
```

Then they enter `13`. Both numbers are visible:

```
  1 2 3 4
1 # 2 3 #
2 # # # #
3 # # # #
4 # # # #
```

The program now calls `Thread.sleep(1)`. 2 and 3 are not a pair, so the cards turn face down and **the grid is printed again as it was before the turn**:

```
  1 2 3 4
1 # # # #
2 # # # #
3 # # # #
4 # # # #
Ei paria, kortit kääntyvät takaisin.
Vuoroja: 1
```

On the next turn the player enters `11` and `22`. Both are the number 1. They stay face up:

```
  1 2 3 4
1 1 # # #
2 # 1 # #
3 # # # #
4 # # # #
Pari löytyi!
Vuoroja: 2
```

## Starting the exercise

Fork this repository to your own GitHub repository with GitHub's **Fork** button, then clone your fork:

```sh
git clone https://github.com/<your-github-username>/14-memory-game.git
```

Open the cloned project in your editor. You need Java 21. Run the game from the repository root:

```sh
./gradlew run          # unix
.\gradlew.bat run      # windows
```

The program reads one line at a time. Spaces at the ends of the line are removed, and exactly two characters must remain, each from 1 to 4. An invalid line is asked again. It does not use up a turn and it does not turn a card. A card that is already face up cannot be turned again: not on the same turn, and not after its pair has been found. A card that was turned back after a miss may be turned again.

## Testing

The parts have ready [JUnit](https://junit.org/) tests in [src/test/java](./src/test/java/). Run them in your editor ([VS Code](https://code.visualstudio.com/docs/java/java-testing), [Eclipse](https://www.vogella.com/tutorials/JUnitEclipse/article.html)) or with Gradle:

```
./gradlew test --tests ArvoKortitTesti       # unix
.\gradlew.bat test --tests ArvoKortitTesti   # windows
```

Add `--info` if you want more detail about a failure. You may add your own tests, but do not change or delete the ones that are already here.

Do not change the names, parameters, or return types of the given classes, methods, and constructors. Otherwise the tests do not compile. Restore a file with `git restore <path>` or with the course system's **Palauta lähtökoodi** (restore starter code) action.

The starter tests do not pass until `arvoKortit` and `aja` are implemented. `onVapaaPaikka` is finished, so the tests that only check it pass immediately. The tests do not wait one second: the game's only pause is `Thread.sleep(1)`.

## Submitting and points

Each part has its own page in the course system (https://jtjuslin.kapsi.fi/java), and the code fields there contain that part's starter. Copy your solution into the fields or write it there. **Testaa ilman palautusta** (test without submitting) runs the part's tests without saving points, and **Lähetä** (submit) sends the solution. A test class is accepted only when every one of its tests passes, and the points are split by the accepted test classes.

**Points in two stages**

1. When your solution passes in the course system, you get **half of the points** for that part.
2. Push everything to your public GitHub repository. Then press **Lähetä tarkistettavaksi** (submit for checking) on the part's page. When the tests pass, you get **full points** for the part. The repository may stay public.

GitHub has no grading YAML workflow (GitHub Actions workflow), and `git push` does not start grading. When you press **Lähetä tarkistettavaksi**, the course system's bot fetches your code and checks it with the same tests. Both stages must be done before the chapter deadline. You can submit as many times as you need, and the best result counts.


## Part 1: deal the pairs *(applied, 40%)*

Open [MuistipeliOhjelma](./src/main/java/muistipeli/MuistipeliOhjelma.java) and fill in `arvoKortit(int parienMaara)`. The start of the method is finished: it sets every `korttipoyta` cell to 0 and every `varatutpaikat` cell to -1. Do not remove that setup. Before the call, `varatutpaikat` is all zeros, so `onVapaaPaikka` returns `false`. Do not change `onVapaaPaikka`.

Deal the pairs like this:

1. The pair number `k` takes the values `1, 2, ..., parienMaara`. Find two cells for 1, then two cells for 2, and so on. The game calls `arvoKortit(8)`, but the parameter must work for other values too: `arvoKortit(1)` leaves only two 1s on the board.
2. Create `Random random = new Random()` with no number inside the parentheses. `new Random(1)` would build the same board every time.
3. Draw a row index and a column index with `random.nextInt(4)`. It returns 0, 1, 2, or 3, so every cell can be chosen, including the top-left one. `nextInt(1, 4)` returns only 1, 2, or 3, which would leave row 0 and column 0 empty.
4. If `onVapaaPaikka(vaaka, pysty)` is `false`, draw new indexes. Repeat until the cell is free. The two cards of one pair must not land on the same cell: placing the first card reserves the cell, so the next draw skips it.
5. Place the card:

```java
korttipoyta[vaaka][pysty] = k;
varatutpaikat[vaaka][pysty] = -2;
```

A new call clears the old board, because the setup is at the top of the method. Eight pairs fill all 16 cells. Each number 1–8 appears exactly twice, and every reserved cell has `varatutpaikat` equal to -2.

Grading runs [ArvoKortitTesti](./src/test/java/muistipeli/ArvoKortitTesti.java).


## Part 2: one turn *(applied, 40%)*

Fill in `aja`. Create the scanner with `new Scanner(System.in)`. Do not close it, because closing it would close `System.in`.

Call `arvoKortit(8)` first. Keep track of which cards are face up in your own array, for example `boolean[][] auki`. Do not set a `korttipoyta` cell back to 0 when a card turns face down: the number is needed to compare the pair. Do not use `varatutpaikat` to remember visibility. It only means free (`-1`) or reserved during the deal (`-2`).

Print these lines first:

```
Muistipeli
Käännä vuorossa kaksi korttia. Pari jää auki, huti kääntyy kiinni.
Paikat ovat 1-pohjaisia ja kirjoitetaan kahtena numerona: 11 on vasen yläkulma, 22 on rivi 2 ja sarake 2, 44 on oikea alakulma.
```

Then repeat until the game is over:

1. Print the grid. A face-down cell is `#`. A face-up cell is the card's number. The shape matches the example: two spaces, the column numbers `1 2 3 4`, and each row starting with the row number.
2. Ask `Ensimmäinen kortti: ` and read one line. Accept the line only when, after trimming, it is exactly two characters from 1 to 4. Otherwise print `Anna kaksi numeroa väliltä 1–4, esimerkiksi 23.` and ask for the same card again.
3. Turn the digits into indexes by subtracting one. If the card is already face up, print `Kortti on jo auki.` and ask again. Otherwise turn it face up and print the grid.
4. Ask `Toinen kortti: ` with the same rules.
5. Print the grid with both numbers just turned visible. Then call exactly `Thread.sleep(1)`.
6. If the numbers are the same, leave the cards face up, print the grid, and print `Pari löytyi!`. If they are not, turn them face down, print the grid as it was before the turn, and print `Ei paria, kortit kääntyvät takaisin.`
7. Increase the turn count by one and print `Vuoroja: N`, where `N` is the number of turns. A miss and a pair each use one turn. An invalid line and an already open card do not.

If input ends while a card is being asked, print `Syöte loppui.` and return from `aja`.

Grading runs [VuoroTesti](./src/test/java/muistipeli/VuoroTesti.java). This part also needs part 1, because the game deals the board itself.


## Part 3: the whole game *(applied, 20%)*

Keep looping until every cell is face up. When the last pair is found, print the grid once more so that every number is visible and there is no `#`. Immediately after that grid, print

```
Kaikki parit löytyivät N vuorolla.
```

`N` is the same turn count as on the last `Vuoroja: N` line. Eight pairs with no miss end in eight turns. One miss and then the eight pairs end in nine turns.

Grading runs [PeliTesti](./src/test/java/muistipeli/PeliTesti.java).


## Licence and authors

Jukka Juslin wrote this exercise from the structure of the course's earlier exercise repositories. It is licensed under the [Creative Commons BY-NC-SA licence](https://creativecommons.org/licenses/by-nc-sa/4.0/).
