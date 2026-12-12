package advent.day5;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.stream.Stream;


public class RhythmicFactory {


    static void main() throws IOException {
        System.out.println(new Divide(7).press("118"));
        System.out.println(new Divide(7).press("16"));
        System.out.println(new Multiply(11).press("0"));
        System.out.println(new Multiply(11).press("123"));

        testWithInput();

        List<Button> buttons = Arrays.stream(Files.readString(Path.of("src/main/resources/advent/day5/example.txt")).split(" "))
//        List<Button> buttons = Arrays.stream(Files.readString(Path.of("src/main/resources/advent/day5/input.txt")).split(" "))
            .map(ButtonFactory::create)
            .toList();

        System.out.println(buttons);
        part2(buttons);
    }

    private static void part2(List<Button> buttons) {
        Set<String> numbers = new HashSet<>();
        int depth = 0;
        collect(buttons, numbers, depth + 1,"");

        int total = 0;
        System.out.println(numbers);
        for (String number : numbers) {
            if (!number.isEmpty()) {
                total += Integer.parseInt(number);
            }
        }
        System.out.println("Total part1 : " + total);


    }

    private static void collect(List<Button> buttons, Set<String> collectedNumbers, int depth, String number) {
        collectedNumbers.add(number);
        if (depth>3) {
            return;
        }
        for (Button button : buttons) {
            String numberCalculated = button.press(number);
            collect(buttons, collectedNumbers, depth+1, numberCalculated);
        }
    }

    private static void part1(List<Button> buttons) {
        int total = 0;
        Set<String> numbers = new HashSet<>();
        for (int i = 0; i < buttons.size(); i++) {
            for (int j = 0; j < buttons.size(); j++) {
                for (int k = 0; k < buttons.size(); k++) {
                    List<Button> threeButtons = new ArrayList<>();
                    threeButtons.add(buttons.get(i));
                    threeButtons.add(buttons.get(j));
                    threeButtons.add(buttons.get(k));
                    numbers.add(apply(threeButtons));
                }
                List<Button> twoButtons = new ArrayList<>();
                twoButtons.add(buttons.get(i));
                twoButtons.add(buttons.get(j));
                numbers.add(apply(twoButtons));

            }
            List<Button> oneButtons = new ArrayList<>();
            oneButtons.add(buttons.get(i));
            numbers.add(apply(oneButtons));
        }
        System.out.println(numbers);
        for (String number : numbers) {
            if (!number.isEmpty()) {
                total += Integer.parseInt(number);
            }
        }
        System.out.println("Total part1 : " + total);
    }

    private static void testWithInput() throws IOException {
        List<String> lines = Files.lines(Path.of("src/main/resources/advent/day5/test.txt")).toList();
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
//        System.out.println(input + " " + buttons);
        return input;
    }
}
