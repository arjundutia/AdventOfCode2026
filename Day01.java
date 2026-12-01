import java.util.*;
import java.nio.file.*;
import java.io.IOException;

public class Day01 {
    public static void main(String[] args) throws IOException {
        List<String> input = Files.readAllLines(
            Path.of("inputs/day01.txt")
        );

        System.out.println("Part 1: " + part1(input));
        System.out.println("Part 2: " + part2(input));
    }

    public static int part1(List<String> input) {
        Map<String, Integer> count = new HashMap<>();

        for (String s : input) {
            if (count.containsKey(s)) {
                count.put(s, count.get(s) + 1);
            } else {
                count.put(s, 1);
            }
        }

        List<Map.Entry<String, Integer>> list = new ArrayList<>(count.entrySet());
        list.sort(Map.Entry.<String, Integer>comparingByValue().reversed());
        List<Map.Entry<String, Integer>> top3 = list.subList(0, 3);

        int product = 1;

        for (Map.Entry<String, Integer> entry : top3) {
            product *= Integer.parseInt(entry.getKey());
        }

        return product;
    }

    public static int part2(List<String> input) {
        Map<String, Integer> count = new HashMap<>();

        for (String s : input) {
            if (count.containsKey(s)) {
                count.put(s, count.get(s) + 1);
            } else {
                count.put(s, 1);
            }
        }

        List<Map.Entry<String, Integer>> list = new ArrayList<>(count.entrySet());
        list.sort(Map.Entry.comparingByValue());
        List<Map.Entry<String, Integer>> top3 = list.subList(0, 3);

        int product = 1;

        for (Map.Entry<String, Integer> entry : top3) {
            product *= Integer.parseInt(entry.getKey());
        }

        return product;
    }
}