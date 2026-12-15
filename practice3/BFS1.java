import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class BFS1 {
    private static class Node {
        private final int value;
        private Node next;

        Node(int value, Node next) {
            this.value = value;
            this.next = next;
        }

        int getValue() { return value; }
        Node getNext() { return next; }
        void setNext(Node next) { this.next = next; }
    }

    private static class Queue {
        private Node head;
        private Node tail;

        boolean isEmpty() {
            return head == null;
        }

        void enqueue(int val) {
            Node node = new Node(val, null);
            if (tail == null) {
                head = node;
            } else {
                tail.setNext(node);
            }
            tail = node;
        }

        int dequeue() {
            if (isEmpty()) {
                throw new IllegalStateException("queue is empty");
            }
            int result = head.getValue();
            head = head.getNext();
            if (head == null) {
                tail = null;
            }
            return result;
        }
    }

    record BFSResult(int[] distances, List<Integer> layers) { }

    static BFSResult search(Graph graph, int start) {
        if (start < 0 || start >= graph.vertexCount()) {
            throw new IndexOutOfBoundsException("vertex out of range: " + start);
        }
        int[] distance = new int[graph.vertexCount()];
        Arrays.fill(distance, -1);
        Queue queue = new Queue();
        queue.enqueue(start);
        distance[start] = 0;

        // обход в ширину
        List<Integer> layers = new ArrayList<>();
        while (!queue.isEmpty()) {
            int current = queue.dequeue();
            int depth = distance[current];
            if (layers.size() == depth) layers.add(0);
            layers.set(depth, layers.get(depth) + 1);
            graph.forEachOutgoing(current, (to, weight) -> {
                if (distance[to] == -1) {
                    distance[to] = distance[current] + 1;
                    queue.enqueue(to);
                }
            });
        }
        return new BFSResult(distance, layers);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;

        int n = scanner.nextInt();
        int m = scanner.nextInt();
        int s = scanner.nextInt();
        int t = scanner.nextInt();

        Graph graph = new AdjacencyListGraph(n, false);
        for (int i = 0; i < m; i++) {
            graph.addEdge(scanner.nextInt(), scanner.nextInt(), 1);
        }

        BFSResult result = search(graph, s);
        StringBuilder output = new StringBuilder();
        output.append("distance=").append(result.distances()[t]).append(" layers=");
        for (int i = 0; i < result.layers().size(); i++) {
            if (i > 0) output.append(',');
            output.append(result.layers().get(i));
        }
        System.out.println(output);
    }
}
