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


        List<Map<String, Integer>>  distancesList = findDistancesList(graph);
        System.out.println("Distances List");
        System.out.println(distancesList);

        String middleValue =  findDistancesList(distancesList);
        System.out.println("Middle value " + middleValue);



    }

    private static String findDistancesList(List<Map<String, Integer>> distancesList) {
        int maxDistance = findMaxDistance(distancesList.get(0));
        System.out.println("Max distance " + maxDistance);
        int middleDistance = maxDistance / 2;
        String middleValue = findMiddleValue(distancesList, middleDistance);
        return middleValue;
    }

    private static List<Map<String, Integer>> findDistancesList(Map<String, Node> graph) {
        List<Node> corners = new ArrayList<>();
        for (Node node : graph.values()) {
            if (node.neighbours.size() == 2) {
                corners.add(node);
            }
        }
        System.out.println(corners);
        List<Map<String, Integer>> distancesList = new ArrayList<>();
        for (Node corner : corners) {
            distancesList.add(calculateDistances(graph, corner));
        }
        return distancesList;



//        Map<String, Integer> distances = calculateDistances(graph, corners.get(0));

        // find corners (2 neighbours)
        // find distance from a corner to last element with BDF
        // middle is distance /2
        // Intersection of middle elements from all corners gives us middle element

    }

    private static String findMiddleValue(List<Map<String, Integer>> distancesList, int middleDistance) {
        Map<String, Integer> middleCounter = new HashMap<>();
        for (Map<String, Integer> distanceMap : distancesList) {
            for (Map.Entry<String, Integer> entry : distanceMap.entrySet()) {
                if (entry.getValue() == middleDistance) {
                    System.out.println(entry.getKey());
                    if (middleCounter.containsKey(entry.getKey())) {
//                        System.out.println("increase: " + entry.getKey());
                        middleCounter.put(entry.getKey(), middleCounter.get(entry.getKey()) + 1);
                    } else {
//                        System.out.println("add first time: " + entry.getKey());
                        middleCounter.put(entry.getKey(), 1);
                    }
                    System.out.println(middleCounter);
                }
            }
        }
        System.out.println("middleCounter");
        System.out.println(distancesList);
        System.out.println(middleCounter);

        String middleElementValue = null;
        for (Map.Entry<String, Integer> entry : middleCounter.entrySet()) {
            if (entry.getValue() == 4) {
                middleElementValue = entry.getKey();
                break;
            }
        }


        return middleElementValue;

    }

    private static int findMaxDistance(Map<String, Integer> distances) {
        int maxDistance = 0;
        for (Integer value : distances.values()) {
            if (value > maxDistance) {
                maxDistance = value;
            }
        }
        return maxDistance;
    }

    private static Map<String, Integer> calculateDistances(Map<String, Node> graph, Node cornerNode) {
        Map<String, Integer> distances = new HashMap<>();
        Set<String> seen = new HashSet<>();
        Queue<Node> queue = new LinkedList<>();
        queue.add(cornerNode);
        seen.add(cornerNode.value);
        distances.put(cornerNode.value, 0);

        while (!queue.isEmpty()) {
            Node polledNode = queue.poll();
            int distance = distances.get(polledNode.value);
            System.out.println(polledNode);

            for (Node neighbour : polledNode.neighbours) {
                if (!seen.contains(neighbour.value)) {
                    queue.add(neighbour);
                    seen.add(neighbour.value);
                    distances.put(neighbour.value, distance + 1);
                }
            }
        }
        System.out.println(distances);

        return distances;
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
        System.out.println("Graph size " + graph.size() + " squrt " + Math.sqrt(graph.size()));
        System.out.println(graph);
        return graph;
    }
}
