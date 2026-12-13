package advent.day6;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class ObscuredAirfield {

    static void main() throws IOException {
        // Map of all nodes
        // update neighbours

        Map<String, Node> graph = buildGraph("src/main/resources/advent/day6/example.txt");
//        Map<String, Node> graph = buildGraph("src/main/resources/advent/day6/input.txt");

//        String middleValue = findMiddle(graph);


    }

    private static Map<String, Node> buildGraph(String path) throws IOException {
        Map<String, Node> graph = new HashMap<>();
        List<String> lines = Files.readAllLines(Path.of(path)).stream().toList();
        for (String line : lines) {
            String[] split = line.split("-");
            String nodeValue = split[0];
            graph.put(nodeValue, new Node(nodeValue));

            String[] neighbours = split[1].split(",");
            for (String neighbour : neighbours) {
                graph.put(neighbour, new Node(neighbour));
            }
        }
        for (String line : lines) {
            String[] split = line.split("-");
            String nodeValue = line.split("-")[0];
            String[] neighbours = split[1].split(",");
            for (String neighbour : neighbours) {
                graph.get(nodeValue).neighbours.add(graph.get(neighbour));
                graph.get(neighbour).neighbours.add(graph.get(nodeValue));
            }
        }
        System.out.println(graph);
        return graph;
    }
}
