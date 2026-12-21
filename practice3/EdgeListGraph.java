import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

// граф на списке рёбер
public final class EdgeListGraph implements EdgeGraph {
    // число вершин графа
    private final int vertexCount;
    // признак направленности графа
    private final boolean directed;
    // каждое ребро хранится один раз
    private final List<WeightedEdge> edges = new ArrayList<>();

    // создание пустого графа
    public EdgeListGraph(int vertexCount, boolean directed) {
        if (vertexCount < 0) {
            throw new IllegalArgumentException("vertexCount must be non-negative");
        }
        this.vertexCount = vertexCount;
        this.directed = directed;
    }

    // получение числа вершин
    @Override
    public int vertexCount() { return vertexCount; }

    // проверка направленности
    @Override
    public boolean isDirected() { return directed; }

    // добавление ребра в список
    @Override
    public void addEdge(int from, int to, long weight) {
        checkVertex(from);
        checkVertex(to);
        edges.add(new WeightedEdge(from, to, weight));
    }

    // поиск ребра в списке
    @Override
    public boolean containsEdge(int from, int to) {
        checkVertex(from);
        checkVertex(to);
        for (WeightedEdge edge : edges) {
            if (edge.from() == from && edge.to() == to) return true;
            // обратное направление
            if (!directed && edge.from() == to && edge.to() == from) return true;
        }
        return false;
    }

    // перебор соседей через список рёбер
    @Override
    public void forEachOutgoing(int from, EdgeConsumer consumer) {
        checkVertex(from);
        if (consumer == null) {
            throw new IllegalArgumentException("consumer must not be null");
        }
        for (WeightedEdge edge : edges) {
            if (edge.from() == from) {
                consumer.accept(edge.to(), edge.weight());
            } else if (!directed && edge.to() == from) {
                // обратное направление
                consumer.accept(edge.from(), edge.weight());
            }
        }
    }

    // перебор всех рёбер по одному разу
    @Override
    public void forEachEdge(Consumer<WeightedEdge> consumer) {
        if (consumer == null) {
            throw new IllegalArgumentException("consumer must not be null");
        }
        edges.forEach(consumer);
    }

    // проверка индекса вершины
    private void checkVertex(int vertex) {
        if (vertex < 0 || vertex >= vertexCount) {
            throw new IndexOutOfBoundsException("vertex out of range: " + vertex);
        }
    }
}
