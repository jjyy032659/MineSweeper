# Minesweeper (Java Console)

A simplified version of Minesweeper that runs in the terminal.

## Features

- Configurable grid size and number of mines
- Mines placed randomly, with no duplicates
- Reveals a count of 0–8 surrounding mines for each square
- Cascading reveal: uncovering a square with zero neighbouring mines opens all adjacent squares, spreading until it reaches numbered squares
- Win when every non-mine square has been revealed
- Lose immediately on hitting a mine

## Requirements

- JDK 17 or later

## How to run

Compile and run from the project folder:

```bash
javac Minesweeper.java
java Minesweeper
```

Or open the folder in VS Code with the **Extension Pack for Java** installed and click **Run** above `main`.

## How to play

On start, enter the grid size and mine count, separated by spaces:

```
Enter row and col and mine: 10 10 10
```

That creates a 10x10 grid with 10 mines.

Then enter a move as a row and column, both zero-indexed:

```
Enter move (row col): 3 5
```

The grid is redrawn after every move.

### Symbols

| Symbol | Meaning |
| --- | --- |
| `-` | Hidden square |
| `0`–`8` | Revealed square, showing how many mines touch it |

## Example

```
- - - - -
- - - - -
- - - - -
- - - - -
- - - - -
Enter move (row col): 0 0
0 0 0 1 -
0 0 0 1 -
0 0 1 2 -
0 0 1 - -
0 0 1 - -
```

