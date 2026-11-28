/**
 Given a reference to a node in a connected undirected graph, return a deep copy of the graph.

 Approach: BFS + Queue + HashMap
 - Time Complexity: O(V + E)
 - Space Complexity: O(V)
 **/

import java.util.*;

public class Clone_Graph {

    static class Node {
        int val;
        List<Node> neighbors;

        Node(int val) {
            this.val = val;
            this.neighbors = new ArrayList<>();
        }
    }

    public static Node cloneGraph(Node node) {
        if (node == null) {
            return null;
        }

        Map<Node, Node> map = new HashMap<>();
        Queue<Node> queue = new LinkedList<>();

        map.put(node, new Node(node.val));
        queue.offer(node);

        while (!queue.isEmpty()) {
            Node current = queue.poll();

            for (Node neighbor : current.neighbors) {
                if (!map.containsKey(neighbor)) {
                    map.put(neighbor, new Node(neighbor.val));
                    queue.offer(neighbor);
                }

                map.get(current).neighbors.add(map.get(neighbor));
            }
        }

        return map.get(node);
    }

    public static void main(String[] args) {
        Node node1 = new Node(1);
        Node node2 = new Node(2);
        Node node3 = new Node(3);
        Node node4 = new Node(4);

        node1.neighbors.add(node2);
        node1.neighbors.add(node4);

        node2.neighbors.add(node1);
        node2.neighbors.add(node3);

        node3.neighbors.add(node2);
        node3.neighbors.add(node4);

        node4.neighbors.add(node1);
        node4.neighbors.add(node3);

        Node cloned = cloneGraph(node1);

        System.out.println("Original Graph Node: " + node1.val);
        System.out.println("Cloned Graph Node: " + cloned.val);
        System.out.println("Cloned Node Neighbors:");

        for (Node neighbor : cloned.neighbors) {
            System.out.print(neighbor.val + " ");
        }
        System.out.println();
    }
}
