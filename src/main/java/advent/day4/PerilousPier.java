package advent.day4;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class PerilousPier {

    private static int patternSize(String barcode) {
        System.out.println("Barcode: " +barcode);
        int distinctColours = countDistinctColours(barcode);


        char[] pattern = null;
        for (int patternSize = distinctColours; patternSize <= barcode.length(); patternSize++) {
            try {
                pattern = applyPattern(barcode, patternSize);
            } catch (RuntimeException ex) {
                continue;
            }
            System.out.println(patternSize);
            System.out.println(pattern);
            break;
        }


        return pattern.length == 0 ? 1 : pattern.length;
    }

    private static char[] applyPattern(String barcode, int patternSize) {
        char[] pattern = new char[patternSize];
        for (int i = 0; i < pattern.length; i++) {
            pattern[i] = '?';
        }

        for (int i = 0; i < barcode.length(); i++) {
            char colour = barcode.charAt(i);
            if (colour == '?') {
                continue;
            }
            int pos = i % pattern.length;
            if (pattern[pos] == '?') {
                pattern[pos] = colour;
            }
            if ((pattern[pos] != colour)) {
                //wrong pattern length, try longer
                throw new RuntimeException("not matching");
            }
        }
        return pattern;
    }

    private static int countDistinctColours(String barcode) {
        Set<Character> set = new HashSet<>();
        for (byte aByte : barcode.getBytes()) {
            set.add((char) aByte);
        }
        int size = set.size();
        return set.contains('?') ? size - 1 : size;
    }


    /**
     * ??bg?v??
     * <p>
     * Count distinct letters
     * Test pattern length for distinct letters
     * <p>
     * Length 1 - use table to map colours to positions - if match keep it, if not try next length till length of barcode
     */

    static void main() throws IOException {

        List<String> barcodes = Files.readAllLines(Path.of("src/main/resources/advent/day4/input.txt"));
        part2(barcodes);
//        part1(barcodes);


//        String input = "rgbrgbrgbr";
//        String input = "?rv";
//        String input = "o??v???y";
//        String input = "??bg?v??";
//        String input = "??b?????";
//        String input = "???";
//        String input = "yg";
//        patternSize(input);
    }

    private static void part1(List<String> barcodes) {
        int count = 0;
        for (String barcode : barcodes) {
            int patternSize = patternSize(barcode);
            System.out.println(barcode + " " + patternSize);
            count += patternSize;
        }
        System.out.println("Pattern size: " + count);
    }

    private static void part2(List<String> barcodes) {

        StringBuilder sb = new StringBuilder();
        for (String barcode : barcodes) {
            sb.append(barcode);
        }
        String barcode = sb.toString();

        int patternSize = patternSize(barcode);
        System.out.println("Pattern size: " + patternSize);
    }
}
