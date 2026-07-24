import java.util.Random;
import java.util.Scanner;

public class MineSweeper {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter row, rol and mine number (like 5 5 3): ");
        String line = sc.nextLine();
        String[] parts = line.split(" "); // ["3", "5", "4"]
        int r = Integer.parseInt(parts[0]); // 3
        int c = Integer.parseInt(parts[1]); // 5
        int mineCount = Integer.parseInt(parts[2]);

        char[][] mines = new char[r][c]; // the truth: '*' or '-'
        char[][] shown = new char[r][c]; // what the player sees: '-' until revealed
        for (int i = 0; i < mines.length; i++) {
            for (int j = 0; j < mines[0].length; j++) {
                mines[i][j] = '-';
                shown[i][j] = '-';
            }
        }
        if (mineCount >= r * c) {
            System.out.println("Too many mines for that grid size.");
            return;
        }
        placeMines(mines, mineCount);

        boolean gameOver = false;

        while (!gameOver) {
            printGrid(shown);

            System.out.print("Enter move (row col): ");
            String moveLine = sc.nextLine();
            String[] moveParts = moveLine.split(" ");
            int moveR;
            int moveC;

            try {
                moveR = Integer.parseInt(moveParts[0]);
                moveC = Integer.parseInt(moveParts[1]);
            } catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
                System.out.println("Please enter two numbers, like: 3 5");
                continue;
            }
            System.out.println("You chose row " + moveR + ", col " + moveC);

            if (moveR < 0 || moveR >= mines.length || moveC < 0 || moveC >= mines[0].length) {
                System.out.println("Off the grid, try again.");
                continue;
            }
            if (mines[moveR][moveC] == '*') {
                System.out.println("boom!");
                gameOver = true;
            } else {
                reveal(mines, shown, moveR, moveC);
                if (hasWon(mines, shown)) {
                    System.out.println("You win!");
                    gameOver = true;
                }
            }

        }

    }

    public static void reveal(char[][] mines, char[][] shown, int row, int col) {
        if (row < 0 || row >= mines.length || col < 0 || col >= mines[0].length) {
            return;
        }
        if (shown[row][col] != '-') {
            return;
        }
        int count = countNeighbours(mines, row, col);
        shown[row][col] = (char) ('0' + count);
        if (count == 0) {
            for (int i = row - 1; i <= row + 1; i++) {
                for (int j = col - 1; j <= col + 1; j++) {
                    reveal(mines, shown, i, j);
                }
            }
        }
    }

    public static boolean hasWon(char[][] mines, char[][] shown) {
        for (int i = 0; i < mines.length; i++) {
            for (int j = 0; j < mines[0].length; j++) {
                if (mines[i][j] != '*' && shown[i][j] == '-') {
                    return false;
                }
            }
        }
        return true;
    }

    public static void placeMines(char[][] grid, int mineCount) {
        if (mineCount >= grid.length * grid[0].length) {
            System.out.println("Too many mines for that grid size.");
            return;
        }
        Random rand = new Random();
        for (int i = 0; i < mineCount; i++) {
            int r = rand.nextInt(grid.length);
            int c = rand.nextInt(grid[0].length);
            if (grid[r][c] != '*') {
                grid[r][c] = '*';
            } else {
                i--;
            }
        }
    }

    public static void printGrid(char[][] grid) {
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                System.out.print(grid[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static int countNeighbours(char[][] grid, int row, int col) {
        int mineCount = 0;

        for (int i = row - 1; i <= row + 1; i++) {
            for (int j = col - 1; j <= col + 1; j++) {

                if (i == row && j == col) {
                    continue; // skip the cell itself
                }
                if (i < 0 || i >= grid.length || j < 0 || j >= grid[0].length) {
                    continue; // skip cells outside the grid
                }
                if (grid[i][j] == '*') {
                    mineCount++;
                }
            }
        }
        // System.out.println(mineCount);
        return mineCount;
    }

}
