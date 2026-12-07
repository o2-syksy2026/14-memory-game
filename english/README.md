Finnish version (default): [../README.md](../README.md)

# Applied exercise: "Memory game"

The board has cards face down. Every letter has a pair: the same letter is on the board twice. The player turns two cards each turn. The program shows the symbols for one second. If the letters match, the cards stay face up. If they do not, they turn face down and the grid is printed again as it was before the turn. The game ends when every pair has been found, and the program reports the number of turns.

You write the classes [Card](./src/main/java/memory/Card.java), [Board](./src/main/java/memory/Board.java), and [Main](./src/main/java/memory/Main.java), including their fields. The [Pause](./src/main/java/memory/Pause.java) interface is already written. The program asks for a row and a column, prints the grid, and calls `Thread.sleep(1000)`. Do not move the wait into the board.

## One turn, as an example

The 2×2 board below is an example where the symbols were placed by hand in this order:

```
B A
A B
```

When you run `./gradlew run` in this folder, the board is 4×4 and the places are chosen again on every run. The turn still works the same way.

At the start every card is face down. `render` returns this text, including the newline after the last line:

```
  0 1
0 # #
1 # #
```

The player first enters `0 0`. B appears:

```
  0 1
0 B #
1 # #
```

Then they enter `0 1`. Both symbols are visible:

```
  0 1
0 B A
1 # #
```

The program now waits one second (`Thread.sleep(1000)`). B and A are not a pair, so the cards turn face down and **the grid is printed again as it was before the turn**:

```
  0 1
0 # #
1 # #
No pair, the cards turn back.
Turns: 1
```

On the next turn the player enters `0 1` and `1 0`. Both are A. They stay visible for a second, remain face up, and the grid is printed again:

```
  0 1
0 # A
1 A #
Pair found!
Turns: 2
```

In the 4×4 pictures in these instructions the symbols are in this order, row by row. In your own game the order is random.

```
B G A D
B A D E
C E G C
F H H F
```

## Starting the exercise

Fork this repository to your own GitHub repository with GitHub's **Fork** button, then clone your fork:

```sh
git clone https://github.com/<your-github-username>/14-memory-game.git
```

Open the cloned project in your editor. You need Java 21. Run the English game from the `english` folder:

```sh
cd english
./gradlew run          # unix
.\gradlew.bat run      # windows
```

From the repository root the same game is:

```sh
./gradlew :english:run
```

The program asks for two whole numbers, a row and a column. Indexes start at zero. The top-left cell is `0 0`. An invalid line is asked again, and it does not use up a turn.

## Testing

The parts have ready [JUnit](https://junit.org/) tests in [src/test/java](./src/test/java/). Run them in your editor ([VS Code](https://code.visualstudio.com/docs/java/java-testing), [Eclipse](https://www.vogella.com/tutorials/JUnitEclipse/article.html)) or with Gradle, from the `english` folder:

```
./gradlew test --tests BoardSetupTest       # unix
.\gradlew.bat test --tests BoardSetupTest   # windows
```

From the repository root, `./gradlew test` runs the Finnish tests and these English tests. Only the English tests:

```
./gradlew :english:test
```

Add `--info` if you want more detail about a failure. You may add your own tests, but do not change or delete the ones that are already here.

Do not change the names, parameters, or return types of the given classes, methods, and constructors. Otherwise the tests do not compile. Restore a file with `git restore <path>` or with the course system's **Restore starter code** action.

You may add private helper methods. Do not move the rules into the main program, and do not call `Thread.sleep` in `Board`. The tests do not wait one second: they give the main program a pause that does not sleep. The real game calls `sleep`, which does `Thread.sleep(1000)`.

## Submitting and points

Each part has its own page in the course system (https://jtjuslin.kapsi.fi/java), and the code fields there contain that part's starter. Copy your solution into the fields or write it there. **Test without submitting** runs the part's tests without saving points, and **Submit** sends the solution. A test class is accepted only when every one of its tests passes, and the points are split by the accepted test classes.

**Points in two steps**

1. When your solution passes in the course system, you get **half of the points** for that part.
2. Push everything to your public GitHub repository. Then press **Submit for review** on the part's page. When the tests pass, you get **full points** for the part. The repository may stay public.

GitHub has no grading YAML workflow (GitHub Actions workflow), and `git push` does not start grading. When you press **Submit for review**, the course system's bot fetches your code and checks it with the same tests. `./gradlew test` at the repository root runs both the Finnish suite and this English suite. Both steps must be done before the chapter deadline. You can submit as many times as you need, and the best result counts.

The Gradle update workflow in this repository builds both projects and skips the tests, because the starter tests are meant to fail until the TODOs are implemented.


## Part 1: the card *(applied, 20%)*

Open [Card](./src/main/java/memory/Card.java). Fill in each `TODO` exactly as the comment says.

* The constructor stores the symbol. If the symbol is `null`, `""`, or only spaces (`isBlank()`), throw `IllegalArgumentException`. A new card is face down: `faceUp` stays `false`.
* `getSymbol` returns the field `symbol`.
* `isFaceUp` returns the field `faceUp`.
* `turnUp` sets `faceUp = true`. A second call is fine.
* `turnDown` sets `faceUp = false`.

Grading runs [BoardSetupTest](./src/test/java/memory/BoardSetupTest.java) for the card. Some tests in that class also need part 2.


## Part 2: deal the pairs onto the board *(applied, 30%)*

Open [Board](./src/main/java/memory/Board.java). You implement both constructors, the fields, the methods `getRows`, `getColumns`, `getTurnCount`, and `getCard`, and the private checks `checkSize` and `checkBounds`. The constructor `Board(int rows, int columns, String[] symbols)` lays out the symbols the tests pass, row by row. Do not change the names, parameters, or return types of the methods.

Call `checkSize` at the start of the constructor. It rejects a board whose rows or columns are not from 1 to 9, whose cell count is odd, or that would have more than 26 pairs.

Deal the pairs in five steps. The same comments are in the code.

1. **Step 1:** compute `pairCount = rows * columns / 2`.
2. **Step 2:** choose the symbols. Pair 0 is `"A"`, pair 1 is `"B"`, and so on. A symbol is made like this: `String.valueOf((char) ('A' + pairIndex))`.
3. **Step 3:** add each symbol to the list `deck` twice. On a 2×2 board the list is `A, A, B, B`.
4. **Step 4:** make a list of free cells. Each cell is `int[] { row, column }`. Visit every row and column and add the cell to the list. Then create `Random random = new Random();` with no number inside the parentheses. The places then change on every run.
5. **Step 5:** visit the symbols in the deck. For each symbol, pick a free cell and place the card:

```java
int picked = random.nextInt(freeCells.size());
int[] cell = freeCells.remove(picked);
cards[cell[0]][cell[1]] = new Card(symbol);
```

`nextInt(freeCells.size())` returns an index from `0` to `freeCells.size() - 1`. `remove` takes that cell away, so two cards cannot land in the same cell. On the next round the list is shorter, and `nextInt` must be called with the new size.

A small example. The free cells are `(0,0)`, `(0,1)`, `(1,0)`, `(1,1)`. If `nextInt(4)` returns 2, remove `(1,0)` and put the next symbol there. Three cells remain.

The tests do not compare card positions on a randomly dealt board. They check that each symbol appears exactly twice, that there are `rows * columns` cards, and that every card starts face down. They also check that the dealt boards are not all identical.

[PairsTest](./src/test/java/memory/PairsTest.java) does the same check and then plays every pair. When the game is over, the grid must not contain `#`, and each letter is visible twice. This test passes only when parts 3 and 4 work as well.


## Part 3: turns *(applied, 30%)*

Implement `turnUp`, `isMatch`, `completeTurn`, and `isGameOver`. Add these fields to the class:

* `openCount` is how many cards have been turned in this turn (0, 1, or 2).
* `firstRow` and `firstColumn` are the first card's position.
* `secondRow` and `secondColumn` are the second card's position.
* `turnCount` grows when a turn is finished.

`turnUp(row, column)` does these things in this order:

1. Call `checkBounds(row, column)`. A position outside the board throws `IllegalArgumentException`.
2. Get `Card card = cards[row][column]`.
3. If `card.isFaceUp()` is true, throw `IllegalArgumentException` with the message `"The card is already face up."`.
4. If `openCount` is already 2, throw `IllegalStateException` with the message `"Finish the turn before turning another card."`.
5. Call `card.turnUp()`.
6. If `openCount` is 0, store the row and column in the first card's fields. Otherwise store them in the second card's fields.
7. Increase `openCount` by one.

`isMatch` returns `false` if `openCount` is not 2. Otherwise compare the two cards' `getSymbol()` results and return `true` only when they are the same.

`completeTurn` throws `IllegalStateException` with the message `"Turn two cards before finishing the turn."` if two cards are not open. If `isMatch()` is false, call `turnDown` on both cards. Set `openCount` to zero and increase `turnCount` by one. A pair stays face up, because those cards are not turned back.

`isGameOver` returns `false` if `openCount` is not 0. Otherwise visit every cell. If some card is not face up, return `false`. If every card is face up, return `true`.

A card that was turned back after a miss may be turned again. A found pair may not. One miss and then the found pairs use one more turn than there are pairs.

Grading runs [GameRulesTest](./src/test/java/memory/GameRulesTest.java).


## Part 4: drawing the grid *(applied, 20%)*

`render` returns a string. Do not call `System.out`. Write the loops yourself. Choose the cell's character like this:

* if the card is face up, append `card.getSymbol()`
* otherwise append `FACE_DOWN` (the character `#`)

Before `completeTurn`, the grid must show the symbols just turned. After a pair they stay visible. After a miss the grid is the same as before the turn.

Grading runs [BoardRenderTest](./src/test/java/memory/BoardRenderTest.java). [MainTest](./src/test/java/memory/MainTest.java) checks the whole printout: first the reveal grid, then the pause, and after a miss the original grid. The test does not sleep for a second, but it checks that the pause length is `1000` milliseconds.

When the parts work, `./gradlew run` in this folder plays a 4×4 board. Each turn shows two symbols for one second. A miss then prints the old grid. A pair stays face up.


## Licence and authors

Jukka Juslin wrote this exercise from the structure of the course's earlier exercise repositories. It is licensed under the [Creative Commons BY-NC-SA licence](https://creativecommons.org/licenses/by-nc-sa/4.0/).
