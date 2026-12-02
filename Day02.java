import java.util.*;
import java.nio.file.*;
import java.io.IOException;

public class Day02 {
    public static void main(String[] args) throws IOException {
        String input = Files.readString(
            Path.of("inputs/day02.txt")
        );

        System.out.println("Part 1: " + part1(input));
        System.out.println("Part 2: " + part2(input));
    }

    public static int part1(String input) {
        char[] characters = input.toCharArray();

        List<Character> map = new ArrayList<>();
        map.add('r');
        map.add('o');
        map.add('y');
        map.add('g');
        map.add('b');
        map.add('v');

        int moves = 0;

        int currIndex = map.indexOf('r');
        int nextIndex = map.indexOf(characters[0]);
        if (nextIndex > currIndex) {
            moves += nextIndex - currIndex;
        } else {
            moves += 6;
        }

        for (int i = 0; i < characters.length - 1; i++) {
            currIndex = map.indexOf(characters[i]);
            nextIndex = map.indexOf(characters[i + 1]);
            if (nextIndex > currIndex) {          
                moves += nextIndex - currIndex;
            } else {
                moves += 6 - Math.abs(nextIndex - currIndex);
            }
        }

        return moves;
    }

    public static int part2(String input) {
        char[] characters = input.toCharArray();
        int[] letterCounts = new int[6];
        for (char c : characters) {
            if (c == 'r') letterCounts[0]++;
            if (c == 'o') letterCounts[1]++;
            if (c == 'y') letterCounts[2]++;
            if (c == 'g') letterCounts[3]++;
            if (c == 'b') letterCounts[4]++;
            if (c == 'v') letterCounts[5]++;
        }

        String result = "r".repeat(letterCounts[0])
            + "v".repeat(letterCounts[5])
            + "b".repeat(letterCounts[4])
            + "g".repeat(letterCounts[3])
            + "y".repeat(letterCounts[2])
            + "o".repeat(letterCounts[1]);

        return part1(result);
    }


}