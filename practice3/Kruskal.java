import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

// алгоритм краскала
public final class Kruskal {
    // запрет создания объекта алгоритма
    private Kruskal() { }

    // построение минимального остовного леса
    public static MinimumSpanningForest minimumSpanningForest(EdgeGraph edgeGraph) {
        if (edgeGraph == null) {
            throw new IllegalArgumentException("edgeGraph must not be null");
        }
        if (edgeGraph.isDirected()) {
            throw new IllegalArgumentException("Kruskal requires an undirected graph");
        }

        // копия списка рёбер
        List<WeightedEdge> sortedEdges = new ArrayList<>();
        edgeGraph.forEachEdge(sortedEdges::add);
        // сортировка рёбер
        sortedEdges.sort(Comparator.comparingLong(WeightedEdge::weight)
                .thenComparingInt(WeightedEdge::from)
                .thenComparingInt(WeightedEdge::to));

        // начальные компоненты
        DisjointSetUnion dsu = new DisjointSetUnion(edgeGraph.vertexCount());
        List<WeightedEdge> chosen = new ArrayList<>();
        long totalWeight = 0;
        // выбор рёбер
        for (WeightedEdge edge : sortedEdges) {
            // ребро между разными компонентами
            if (dsu.union(edge.from(), edge.to())) {
                chosen.add(edge);
                totalWeight = Math.addExact(totalWeight, edge.weight());
            }
        }
        // формирование результата
        return new MinimumSpanningForest(chosen, totalWeight, dsu.componentCount());
    }
}
