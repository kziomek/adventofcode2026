package advent.day5;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class RhythmicFactory {


    static void main() throws IOException {

        testWithInput();

        List<Button> buttons = Arrays.stream(Files.readString(Path.of("src/main/resources/advent/day5/input.txt")).split(" "))
            .map(ButtonFactory::create)
            .toList();

        System.out.println(buttons);
        String result = apply(buttons);
        System.out.println(result);
    }

    private static void testWithInput() throws IOException {
        List<String> lines = Files.lines(Path.of("src/main/resources/advent/day5/example.txt")).toList();
        for (String line : lines) {
            String[] split = line.split(":");
            String expectedResult = split[0];
            List<Button> buttons = Arrays.stream(split[1].trim().replace("][", "] [")
                    .split(" "))
                .map(ButtonFactory::create)
                .toList();
            String result = apply(buttons);
            if (!expectedResult.equals(result)) {
                throw new RuntimeException("Result " + result + " do not match expected result " + expectedResult + " for line " + line);
            } else {
                System.out.println("Result " + result + " matches expected result " + expectedResult + " for line " + line);
            }
        }

    }

    private static String apply(List<Button> buttons) {
        String input = "";
        for (Button button : buttons) {
            input = button.press(input);
        }
        return input;
    }
}
