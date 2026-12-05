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
        int rowLength = grid.length;
        for (int col2 = col + 1; col2 < colLength; col2++) {
            for (int row2 = row; row2 < rowLength; row2++) {
                if (grid[row2][col2] == '#') {
                    int colDistance = col2 - col;
                    int rowDistance = row2 - row;
                    if (isTree(grid, row + colDistance, col - rowDistance)
                        && isTree(grid, row2 + colDistance, col2 - rowDistance)) {
                        squareCount++;
                        System.out.println("[" + row + "," + col + "][" + row2 + "," + col2 + "] colDistance: " + colDistance);
                        System.out.println("[" + (row + colDistance) + "," + (col - rowDistance) + "][" + (row2 + colDistance) + "," + (col2 - rowDistance) + "]");
                        System.out.println();
                    }
                }
            }

        }
        return squareCount;
    }

    private static boolean isTree(char[][] grid, int row, int col) {
        if (row >= grid.length || col >= grid[0].length || row < 0 || col < 0) {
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
//        return Files.readAllLines(Path.of("src/main/resources/advent/day3/example_p2_196_1.txt"))
        return Files.readAllLines(Path.of("src/main/resources/advent/day3/input.txt"))
            .stream()
            .map(String::toCharArray)
            .toArray(char[][]::new);
    }
}
