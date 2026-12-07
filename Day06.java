import java.util.*;
import java.nio.file.*;
import java.io.IOException;
import java.util.stream.Collectors;

public class Day06 {
    public static void main(String[] args) throws IOException {
        List<String> input = Files.readAllLines(
                Path.of("inputs/day06.txt"));

        System.out.println("Part 1: " + part1(input));
        // System.out.println("Part 2: " + part2(input));
    }

    public static int part1(List<String> input) {        
        Map<Integer, Set<Integer>> connections = convertToMap(input);

        int[] corners = new int[4];
        int currCorner = 0;
    
        for (int k : connections.keySet()) {
            if (connections.get(k).size() == 2) {
                corners[currCorner] = k;
                currCorner++;
            }
        }

        return bfs(connections, corners);
    }

    public static int bfs(Map<Integer, Set<Integer>> connections, int[] corners) {
        Deque<Integer> deque = new ArrayDeque<>();
        for (int c : corners) {
            deque.add(c);
        }

        while (deque.size() > 1) {
            int key = deque.getFirst();
            Set<Integer> friends = connections.get(key);
            if (friends != null) {
                for (int k : friends) {
                    if (connections.containsKey(k)) {
                        deque.addLast(k);
                    }
                }
            }
            connections.remove(key);
            deque.removeFirst();
        }

        return deque.getFirst();
    }

    public static Map<Integer, Set<Integer>> convertToMap(List<String> input) {
        Map<Integer, Set<Integer>> connections = new HashMap<>();
        
        for (String s : input) {
            int a = Integer.valueOf(s.substring(0, s.indexOf("-")));
            String connects = s.substring(s.indexOf("-") + 1);
            Set<Integer> connectSet = Arrays.stream(connects.split(","))
                                        .map(Integer::parseInt)
                                        .collect(Collectors.toSet());
            connections.putIfAbsent(a, new HashSet<>());
            connections.get(a).addAll(connectSet);
            for (int b : connectSet) {
                connections.putIfAbsent(b, new HashSet<>());
                connections.get(b).add(a);
            }
        }

        return connections;
    }

}
