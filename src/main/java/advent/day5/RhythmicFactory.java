package advent.day5;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;

public class RhythmicFactory {


    static void main() throws IOException {
        int num = 123;
        System.out.println(Integer.toOctalString(173));

        List<Button> button = Arrays.stream(Files.readString(Path.of("src/main/resources/advent/day5/input.txt"))
            .split(" "))
            .map(ButtonFactory::create)
            .toList();
        System.out.println(button);
    }
}
