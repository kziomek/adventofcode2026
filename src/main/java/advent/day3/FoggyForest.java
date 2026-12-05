package advent.day3;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FoggyForest {

    static void main() throws IOException {
        char[][] grid = loadForestGrid();

        //for each line
        //for each #1 and #2 check up and down for squeres
        int squares = 0;
        print(grid);
        for (int row = 0; row < grid.length; row++) {
            for (int col = 0; col < grid[0].length; col++) {
                squares += countSquares(grid, row, col);
            }
        }
        System.out.println("Squares: " + squares);


    }

    private static int countSquares(char[][] grid, int row, int col) {
        int squareCount = 0;
        if (grid[row][col] != '#') { // no tree
            return 0;
        }
        int colLength = grid[0].length;
        for (int col2 = col + 1; col2 < colLength; col2++) {
            if (grid[row][col2] == '#') {
                int distance = col2 - col;
                if (isTree(grid, row + distance, col) && isTree(grid, row + distance, col2)) {
                    squareCount++;
                    System.out.println("[" + row + "," + col + "][" + row + "," + col2 + "] distance: " + distance);
                    System.out.println("[" + (row + distance) + "," + col + "][" + (row + distance) + "," + col2 + "]");
                    System.out.println();
                }
            }

        }
        return squareCount;
    }

    private static boolean isTree(char[][] grid, int row, int col) {
        if (row >= grid.length || col >= grid[0].length) {
            return false;
        } else {
            return grid[row][col] == '#';
        }
    }

    private static void print(char[][] grid) {
        for (char[] row : grid) {
            for (char c : row) {
                System.out.print(c);
            }
            System.out.println();

        }
    }

    private static char[][] loadForestGrid() throws IOException {
//        return Files.readAllLines(Path.of("src/main/resources/advent/day3/example_30_1.txt"))
        return Files.readAllLines(Path.of("src/main/resources/advent/day3/input.txt"))
            .stream()
            .map(String::toCharArray)
            .toArray(char[][]::new);
    }
}
