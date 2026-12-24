package pavlov24.graph;

/** Узел внутреннего связанного списка смежности. */
final class AdjacencyListNode {

    private final int to;
    private final long weight;
    private final AdjacencyListNode next;

    AdjacencyListNode(int to, long weight, AdjacencyListNode next) {
        this.to = to;
        this.weight = weight;
        this.next = next;
    }

    // номер соседней вершины
    int getTo() { return to; }
    // вес ребра
    long getWeight() { return weight; }
    // следующий узел списка
    AdjacencyListNode getNext() { return next; }
}
