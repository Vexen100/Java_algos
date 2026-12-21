// граф на списках смежности
public class AdjacencyListGraph implements Graph {

    // начала списков соседей
    private final AdjacencyListNode[] heads;
    // признак направленности графа
    private final boolean directed;

    // создание пустых списков соседей
    public AdjacencyListGraph(int vertexCount, boolean directed) {
        if (vertexCount < 0) {
            throw new IllegalArgumentException("vertexCount must be non-negative");
        }
        this.heads = new AdjacencyListNode[vertexCount];
        this.directed = directed;
    }

    // получение числа вершин
    @Override
    public int vertexCount() {
        return this.heads.length;
    }

    // проверка направленности
    @Override
    public boolean isDirected() {
        return directed;
    }

    // добавление ребра
    @Override
    public void addEdge(int from, int to, long weight) {
        checkVertex(from);
        checkVertex(to);
        // вставка в начало списка
        this.heads[from] = new AdjacencyListNode(to, weight, this.heads[from]);
        if (!directed) { // обратное ребро
            this.heads[to] = new AdjacencyListNode(from, weight, this.heads[to]);
        }
    }

    // поиск ребра среди соседей
    @Override
    public boolean containsEdge(int from, int to) {
        checkVertex(from);
        checkVertex(to);
        for (AdjacencyListNode node = heads[from]; node != null; node = node.getNext()) {
            if (node.getTo() == to) {
                return true;
            }
        }
        return false;
    }

    // действие для каждого соседа
    @Override
    public void forEachOutgoing(int from, EdgeConsumer consumer) {
        checkVertex(from);
        if (consumer == null) {
            throw new IllegalArgumentException("consumer must not be null");
        }
        // обход соседей
        for (AdjacencyListNode node = heads[from];
             node != null;
             node = node.getNext()
        ) {
            consumer.accept(node.getTo(), node.getWeight());
        }
    }

    // проверка индекса вершины
    private void checkVertex(int vertex) {
        if (vertex < 0 || vertex >= heads.length) {
            throw new IndexOutOfBoundsException("vertex out of range: " + vertex);
        }
    }
}
