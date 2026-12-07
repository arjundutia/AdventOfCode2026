import java.util.*;
import java.nio.file.*;
import java.io.IOException;

public class Day05 {
    public static void main(String[] args) throws IOException {
        String input = Files.readString(
                Path.of("inputs/day05.txt"));

        System.out.println("Part 1: " + part1(input));
        System.out.println("Part 2: " + part2(input));
    }

    public static int part1(String input) {
        List<String> buttons = Arrays.asList(input.split(" "));

        int sum = 0;
        Set<Integer> numbers = new HashSet<>();

        for (String b1 : buttons) {
            for (String b2 : buttons) {
                for (String b3 : buttons) {
                    int curr = val(b3, val(b2, val(b1, 0)));
                    if (!numbers.contains(curr)) {
                        sum += curr;
                        numbers.add(curr);
                    }
                }
            }
        }

        return sum;
    }

    public static int part2(String input) {
        List<String> buttons = Arrays.asList(input.split(" "));

        Set<Integer> visited = new HashSet<>();
        visited.add(0);

        dfs(0, buttons, visited);

        return visited.stream().mapToInt(Integer::intValue).sum();
    }

    public static void dfs(int curr, List<String> buttons, Set<Integer> visited) {
        for (String button : buttons) {
            int val = val(button, curr);
            if (val <= 9999 && visited.add(val)) {
                dfs(val, buttons, visited);
            }
        }
    }

    public static int val(String button, int curr) {
        if (button.contains("*")) {
            int A = Integer.parseInt(button.substring(2, button.indexOf("]")));
            return multiply(curr, A);
        } else if (button.contains("/")) {
            int A = Integer.parseInt(button.substring(2, button.indexOf("]")));
            return divide(curr, A);
        } else if (button.contains("->")) {
            int A = Integer.parseInt(button.substring(1, button.indexOf("-")));
            int B = Integer.parseInt(button.substring(button.indexOf(">") + 1, button.indexOf("]")));
            return replace(curr, A, B);
        } else if (button.contains("oct")) {
            return oct(curr);
        } else if (button.contains("bksp")) {
            return bksp(curr);
        } else {
            int A = Integer.parseInt(button.substring(1, button.indexOf("]")));
            return append(curr, A);
        }
    }

    public static int append(int curr, int A) {
        return curr * 10 + A;
    }

    public static int multiply(int curr, int A) {
        return curr * A;
    }

    public static int divide(int curr, int A) {
        return curr / A;
    }

    public static int replace(int curr, int A, int B) {
        StringBuilder sb = new StringBuilder(String.valueOf(curr));
        char aChar = (char) (A + '0');
        char bChar = (char) (B + '0');

        for (int i = 0; i < sb.length(); i++) {
            if (sb.charAt(i) == aChar) {
                sb.setCharAt(i, bChar);
            }
        }

        return Integer.parseInt(sb.toString());
    }

    public static int oct(int curr) {
        return Integer.parseInt(Integer.toOctalString(curr));
    }

    public static int bksp(int curr) {
        return curr / 10;
    }

}
