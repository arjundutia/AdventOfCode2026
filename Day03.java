import java.util.*;
import java.nio.file.*;
import java.io.IOException;

public class Day03 {
    public static void main(String[] args) throws IOException {
        List<String> input = Files.readAllLines(
            Path.of("inputs/day03.txt")
        );

        System.out.println("Part 1: " + part1(input));
        //System.out.println("Part 2: " + part2(input));
    }

    public static int part1(List<String> input) {
        char[][] grid = new char[input.size()][];

        for (int i = 0; i < input.size(); i++) {
            grid[i] = input.get(i).toCharArray();
        }

        int count = 0;

        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[0].length; c++) {
                if (grid[r][c] != '#') continue;
                for (int curr = c + 1; curr < grid[0].length; curr++) {
                    if (grid[r][curr] != '#') continue;
                    int side = curr - c;
                    if (r + side < grid.length && c + side < grid[0].length) {
                        if (grid[r + side][c] == '#' && grid[r + side][c + side] == '#') {
                            count++;
                        }
                    }
                }
            }
        }

        return count;
    }

}