package advent.day2;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class FulminatingFarmland {
    static void main() throws IOException {
        String program = Files.readString((Path.of("src/main/resources/advent/day2/input.txt")));

//        program = "obbvb";
        String pattern = "roygbv";

        int distance = part1(program, pattern);

        System.out.println("program: " + program);
        System.out.println("distance: " + distance);

    }

    private static int part1(String program, String pattern) {
        int pos = 0;
        int distance = 0;

        for (byte programStep : program.getBytes()) {
            System.out.println("program step: " + (char)programStep);
            System.out.println("pattern step: " + (char) pattern.getBytes()[pos]);
            int moved = 0;
            while (moved == 0 || pattern.getBytes()[pos] != programStep) {
                moved++;
                pos++;
                pos %= pattern.length();
            }
            System.out.println("moved " + moved);
            distance += moved;

//            distance+=move(pattern, nextPosition);
        }
        return distance;
    }
}
