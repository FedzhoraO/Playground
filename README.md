# Playground

A small Kotlin/JVM project with solutions to two problems, both in
[`src/main/kotlin/Main.kt`](src/main/kotlin/Main.kt):

- **Fruit sorting** (`sortFruit`): counts the adjacent swaps needed to move all oranges (`o`) after the other fruit.
- **Clock angle** (`clockAngle`): finds the smaller angle, in degrees, between the hour and minute hands.

## Setup

You need JDK 25 and IntelliJ IDEA. Gradle comes with the wrapper, and it can
download JDK 25 if you don't have it, but the wrapper needs some JDK installed to start.

1. Clone the repository:

   ```shell
   git clone https://github.com/FedzhoraO/Playground.git
   cd Playground
   ```

2. Build it (on Windows, use `gradlew.bat build`):

   ```shell
   ./gradlew build
   ```

3. Open the folder in IntelliJ IDEA and let the Gradle sync finish.

## Run

### Choose a problem

`main()` contains a block of code for each problem, and only one should be active
at a time. Fruit sorting is active by default. To check the clock angle instead,
comment out the fruit sorting block and uncomment the clock angle block at the
top of `main()`. Do the reverse to switch back.

In IntelliJ IDEA, select the lines and press `Cmd+/` (macOS) or `Ctrl+/`
(Windows/Linux) to toggle comments.

### Start the program

Open `Main.kt`, click the run icon next to `fun main()`, then type one line of
input in the Run window and press Enter.

| Problem | Input | Example input | Output |
|---|---|---|---|
| Fruit sorting | List of single-letter fruit, `o` for orange, without spaces | `["o","a","o","a"]` | `3` |
| Clock angle | Hour and minute, separated by a space | `3 30` | `75` |

## Known limitations

- Switching problems means editing `main()`; there is no menu or command-line option.
- There is no Gradle `run` task, so `./gradlew run` does not work.
- Each run reads one line of input, then exits.
- Fruit sorting treats every character except lowercase `o` as another fruit. This
  includes spaces and uppercase `O`, and full names such as `orange` are split into letters.
- Clock angle does not check ranges, so a time like `25 90` still prints a result.
  If the line has fewer than two whole numbers, it prints nothing.
- There are no automated tests yet.

---

This README was generated with [Claude Code](https://claude.com/claude-code).
