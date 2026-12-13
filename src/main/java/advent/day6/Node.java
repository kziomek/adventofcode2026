package advent.day6;

import java.util.HashSet;
import java.util.Set;

public class Node {
    private String value;
    Set<Node> neighbours = new HashSet<>();

    public Node(String value) {
        this.value = value;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (Node neighbour : neighbours) {
            sb.append(" ").append(neighbour.value);
        }

        return "Node{" +
            "value='" + value + '\'' +
            ", neighbours=" + sb +
            '}';
    }
}
