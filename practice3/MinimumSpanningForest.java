import java.util.List;

// результат построения остовного леса
// edges — выбранные рёбра, totalWeight — стоимость, componentCount — число компонент
public record MinimumSpanningForest(List<WeightedEdge> edges, long totalWeight, int componentCount) {
    // неизменяемый список рёбер
    public MinimumSpanningForest {
        edges = List.copyOf(edges);
    }

    // проверка связности остова
    public boolean isSpanningTree() {
        return componentCount == 1;
    }
}
