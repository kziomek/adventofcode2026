package advent.day1;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DustyShed {


    static void main() throws IOException {
//        List<Integer> numbers = loadNumbers("src/main/resources/advent/day1/example.txt");
        List<Integer> numbers = loadNumbers("src/main/resources/advent/day1/input.txt");
        System.out.println(numbers);

        Map<Integer, Integer> counts = new HashMap<>();
        for (Integer number : numbers) {
            if (counts.containsKey(number)) {
                counts.put(number, counts.get(number) + 1);
            } else {
                counts.put(number, 1);
            }
        }

        int multiplied = 1;
        for (int i = 1; i <= 3; i++) {
            int key = pollMax(counts);
            counts.remove(key);
            multiplied *= key;
        }
        System.out.println("Multiplied: " + multiplied);

    }

    private static int pollMax(Map<Integer, Integer> counts) {
        int maxValue = 0;
        int maxKey = 0;
        for (Integer key : counts.keySet()) {
            int value = counts.get(key);
            if (value > maxValue) {
                maxValue = value;
                maxKey = key;
            }
        }

        return maxKey;
    }

    private static List<Integer> loadNumbers(String path) throws IOException {
        List<Integer> numbers;
        try (var lines = Files.lines(Path.of(path))) {
            numbers = lines
                .map(String::trim)
                .map(Integer::parseInt)
                .toList();
        }
        return numbers;
    }
}
