package advent.day6;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class ObscuredAirfield {

    static void main() throws IOException {
        // Map of all nodes
        // update neighbours

//        Map<String, Node> graph = buildGraph("src/main/resources/advent/day6/example.txt");
        Map<String, Node> graph = buildGraph("src/main/resources/advent/day6/input.txt");


        List<Map<String, Integer>> distancesList = findDistancesList(graph);
        System.out.println("Distances List");
        System.out.println(distancesList);

        String middleValue = findDistancesList(distancesList);
        System.out.println("Middle value " + middleValue);

        String coordinates = findCoordinate(distancesList, graph);
//        System.out.println(coordinates);


    }

    private static String findCoordinate(List<Map<String, Integer>> distancesList, Map<String, Node> graph) {
        //create grid size of squrt graph size


        for (Map<String, Integer> distanceMap : distancesList) {
            populateGrid(distanceMap, graph, "2026");
//            break; //TODO REMOVE ME

        }


        // For each corner from list
        // populate grid with layers distance from point 0,0 -> 0, 1, 2
        // adjust grid by coordinate ID 1
        // if ID 1 2 3 do not match then continue to next corner
        // return coordinates for 2026
        return null;
    }

    private static void populateGrid(Map<String, Integer> distanceMap, Map<String, Node> graph, String lightNumber) {
        int gridSize = (int) Math.sqrt(graph.size());


        System.out.println(distanceMap);
        int maxDistance = findMaxDistance(distanceMap);
        System.out.println(maxDistance);
        Map<Integer, List<String>> distanceListMap = invertDistanceMap(distanceMap);


        String[][] grid = new String[gridSize][gridSize];
        grid[0][0] = distanceListMap.get(0).get(0);
        grid[0][1] = distanceListMap.get(1).get(0);
        grid[1][0] = distanceListMap.get(1).get(1);
        for (int dist = 2; dist <= maxDistance; dist++) { // TODO layer 1 can be initiated in 2 different ways
            populateLayer(grid, dist, distanceListMap, graph);
        }
        printGrid(grid);
        System.out.println();
        findCoordinateForLight(grid, lightNumber);


        // FLIP GRID
        System.out.println("Flipped grid");
        grid = new String[gridSize][gridSize];
        grid[0][0] = distanceListMap.get(0).get(0);
        grid[1][0] = distanceListMap.get(1).get(0);
        grid[0][1] = distanceListMap.get(1).get(1);
        for (int dist = 2; dist <= maxDistance; dist++) { // TODO layer 1 can be initiated in 2 different ways
            populateLayer(grid, dist, distanceListMap, graph);
        }
        printGrid(grid);
        findCoordinateForLight(grid,lightNumber);


//        System.out.println(grid);
    }

    private static String findCoordinateForLight(String[][] grid, String lightNumber) {
//        int i1 = 11, j1 = 20;
//        int i2 = 10, j2 = 22;
//        int i3 = 12, j3 = 20;

        int i1 = 47, j1 = 30;
        int i2 = 29, j2 = 59;
        int i3 = 56, j3 = 35;


        int v = -1, w = -1;
        boolean iMatch = false;
        boolean jMatch = false;

        // calculate vector
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid.length; j++) {
                if (grid[i][j].equals("1")) {
                    v = i1 - i;
                    w = j1 - j;
                }
            }
        }

        //verify flip and orientation is correct
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid.length; j++) {
                if (grid[i][j].equals("2")) {
                    if (i + v == i2 && j + w == j2) {
                        System.out.println("Position 2 matching");
                    } else {
                        return null;
                    }
                }
                if (grid[i][j].equals("3")) {
                    if (i + v == i3 && j + w == j3) {
                        System.out.println("Position 3 matching");
                    } else {
                        return null;
                    }
                }
            }
        }

        System.out.println("find coordinates for " +lightNumber);
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid.length; j++) {
                if (grid[i][j].equals(lightNumber)) {
                    System.out.println("" + (i + v) + "," + (j + w));
                    return "" + (i + v) + "," + (j + w);
                }
            }
        }

        return null;
    }

    private static void printGrid(String[][] grid) {
        for (String[] rows : grid) {
            for (String row : rows) {
                System.out.print(row);
                System.out.print("\t");
            }
            System.out.println();

        }

    }

    private static void populateLayer(String[][] grid, int dist, Map<Integer, List<String>> distanceListMap, Map<String, Node> graph) {
        // TODO Layer at distance 1 might need to be considered at two ways, possibly we need to consider both
//        System.out.println("populate layer");
        List<Coordinate> coordinatesToPopulate = new LinkedList<>();
        for (int i = 0; i <= dist; i++) {
            int j = dist - i;
            if (i < grid.length && j < grid.length) {
//                System.out.println("[" + i + "],[" + j + "]");
                coordinatesToPopulate.add(new Coordinate(i, j));
            }
            // TODO collect coordinatesToPopulate to populate/matched with nodes from distanceListMap
//            populateCell(grid, i, j, distanceListMap.get(dist), graph);
        }
        populateLayerCoordinates(grid, coordinatesToPopulate, distanceListMap.get(dist), graph);

    }

    private static void populateLayerCoordinates(String[][] grid, List<Coordinate> points, List<String> unallocatedNodeValues, Map<String, Node> graph) {
        // first iterate unallocatedNodeValues against points - must match 2 neighbours to get allocated
        // then allocate those matching 1 neighbours - edges
        Set<String> allocatedValues = new HashSet<>();
        for (String unallocatedNodeValue : unallocatedNodeValues) {
            if (allocate(graph, grid, unallocatedNodeValue, points, 2)) {
                allocatedValues.add(unallocatedNodeValue);
            }
            ;
        }
        for (String unallocatedNodeValue : unallocatedNodeValues) {
            if (allocatedValues.contains(unallocatedNodeValue)) {
                continue;
            }
            allocate(graph, grid, unallocatedNodeValue, points, 1);
        }
    }

    private static boolean allocate(Map<String, Node> graph, String[][] grid, String unallocatedNodeValue, List<Coordinate> points, int matchesRequired) {

        for (Coordinate point : points) {
            if (matchesRequired == matchNeighbours(graph, grid, unallocatedNodeValue, point)) {
                grid[point.i][point.j] = unallocatedNodeValue;
                points.remove(point);
                return true;
            }
        }
        return false;
    }

    private static int matchNeighbours(Map<String, Node> graph, String[][] grid, String unallocatedNodeValue, Coordinate point) {
        int matchCount = 0;
        for (Node neighbour : graph.get(unallocatedNodeValue).neighbours) {
            if (point.i - 1 >= 0 && neighbour.value.equals(grid[point.i - 1][point.j])) {
                matchCount++;
            }
            if (point.j - 1 >= 0 && neighbour.value.equals(grid[point.i][point.j - 1])) {
                matchCount++;
            }
        }
        return matchCount;
    }

    //TODO populate cell needs to be improved as 6 went into 7's place and broke following population

//    private static void populateCell(String[][] grid, int i, int j, List<String> unallocatedNodeValues, Map<String, Node> graph) {
//        if (i >= grid.length || j >= grid.length) {
//            return;
//        }
//        if (unallocatedNodeValues.size() == 1) {
//            grid[i][j] = unallocatedNodeValues.removeFirst();
//        }
//        for (String unallocatedNodeValue : unallocatedNodeValues) { // TODO if one match only, the can be allocated, otherwise move it to end of queue and try again second time after exact allocations complete
//            if (!matchNeighbour(grid, i - 1, j, graph.get(unallocatedNodeValue)) || !matchNeighbour(grid, i, j - 1, graph.get(unallocatedNodeValue))) {
//                continue;
//            }
//            grid[i][j] = unallocatedNodeValue;
//            unallocatedNodeValues.remove(unallocatedNodeValue);
//            break;
//        }
//
//    }

//    private static boolean matchNeighbour(String[][] grid, int i, int j, Node unallocatedNode) {
//        if (i < 0 || j < 0) {
//            return true;
//        }
//
//        for (Node neighbour : unallocatedNode.neighbours) {
//            if (neighbour.value.equals(grid[i][j])) {
//                return true;
//            }
//        }
//        return false;
//    }


    private static Map<Integer, List<String>> invertDistanceMap(Map<String, Integer> distanceMap) {

        Map<Integer, List<String>> distanceListMap = new HashMap<>();

        for (Map.Entry<String, Integer> entry : distanceMap.entrySet()) {
            String nodeValue = entry.getKey();
            int distance = entry.getValue();
            if (distanceListMap.get(distance) == null) {
                distanceListMap.put(distance, new ArrayList<>());
            }
            distanceListMap.get(distance).add(nodeValue);
        }


        System.out.println(distanceListMap);
        return distanceListMap;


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
