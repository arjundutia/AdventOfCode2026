import java.util.*;
import java.nio.file.*;
import java.io.IOException;

public class Day04 {
    public static void main(String[] args) throws IOException {
        List<String> input = Files.readAllLines(
                Path.of("inputs/day04.txt"));

        System.out.println("Part 1: " + part1(input));
        System.out.println("Part 2: " + part2(input));
    }

    public static int part1(List<String> input) {
        int sum = 0;

        for (String barcode : input) {
            int patternLength = 1;
            while (!isValid(barcode, patternLength)) {
                patternLength++;
            }
            sum += patternLength;
        }

        return sum;
    }

    public static int part2(List<String> input) {
        String barcode = "";
        for (String b : input) {
            barcode += b;
        }

        int patternLength = 1;
        while (!isValid(barcode, patternLength)) {
            patternLength++;
        }

        return patternLength;
    }

    public static boolean isValid(String barcode, int patternLength) {
        char[] slot = barcode.substring(0, patternLength).toCharArray();

        for (int i = 0; i < barcode.length(); i++) {
            char curr = barcode.charAt(i);
            char ideal = slot[i % patternLength];

            if (!(curr == ideal || curr == '?' || ideal == '?')) {
                return false;
            }
            if (curr != '?' && ideal == '?') {
                slot[i % patternLength] = curr;
            }
        }
        return true;
    }
}