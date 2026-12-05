package advent.day2;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FulminatingFarmland {
    static void main() throws IOException {
//        String program = Files.readString((Path.of("src/main/resources/advent/day2/example1.txt")));
        String program = Files.readString((Path.of("src/main/resources/advent/day2/input.txt")));

//        program = "obbvb";
//        program = "rybryb";
//        program = "roygbvroygbvroygbv";
        String pattern = "roygbv";

        int distance = part2(program, pattern);

        System.out.println("program: " + program);
        System.out.println("distance: " + distance);

    }

    private static int part2(String program, String pattern) {
        Map<Character, Integer> counterStepMap = new HashMap<>();
        for (byte programStep : program.getBytes()) {
            counterStepMap.merge((char) programStep, 1, Integer::sum);
        }
        int moves = 0;
        int pos = 0;
        for (int i = 0; i < pattern.length(); i++) {
            char patternStep = (char) pattern.getBytes()[( pattern.length() - i) % pattern.length()];
            Integer waypointCount = counterStepMap.get(patternStep);

            if (waypointCount == null) {
                continue;
            }

            //calculate first move
            int firstMove = 0;
            do {
                firstMove++;
                pos = (pos + 1) % pattern.length();
            } while ((char) pattern.getBytes()[pos] != patternStep);

            moves += firstMove;
            moves += pattern.length() * (waypointCount - 1);

        }
        return moves;
    }

    private static int part1(String program, String pattern) {
        int pos = 0;
        int distance = 0;

        for (byte programStep : program.getBytes()) {
            System.out.println("program step: " + (char) programStep);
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
